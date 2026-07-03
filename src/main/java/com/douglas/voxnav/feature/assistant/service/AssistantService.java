package com.douglas.voxnav.feature.assistant.service;

import com.douglas.voxnav.feature.assistant.dto.internal.GeminiTutorialLocationDecision;
import com.douglas.voxnav.feature.assistant.dto.internal.TutorialCatalogStepDto;
import com.douglas.voxnav.feature.assistant.dto.internal.TutorialCatalogTutorialDto;
import com.douglas.voxnav.feature.assistant.dto.request.AssistantAskRequest;
import com.douglas.voxnav.feature.assistant.dto.request.AssistantContinueRequest;
import com.douglas.voxnav.feature.assistant.dto.response.AssistantGuidanceResponse;
import com.douglas.voxnav.feature.history.enums.HistoryEventType;
import com.douglas.voxnav.feature.history.service.HistoryService;
import com.douglas.voxnav.feature.overlay.dto.request.CreateOverlayHintRequest;
import com.douglas.voxnav.feature.overlay.dto.response.OverlayHintResponse;
import com.douglas.voxnav.feature.overlay.service.OverlayHintService;
import com.douglas.voxnav.feature.session.entity.Session;
import com.douglas.voxnav.feature.session.service.SessionService;
import com.douglas.voxnav.feature.speech.service.SpeechService;
import com.douglas.voxnav.feature.tutorial.dto.request.StartTutorialRequest;
import com.douglas.voxnav.feature.tutorial.dto.response.TutorialProgressResponse;
import com.douglas.voxnav.feature.tutorial.entity.Tutorial;
import com.douglas.voxnav.feature.tutorial.entity.TutorialProgress;
import com.douglas.voxnav.feature.tutorial.entity.TutorialStep;
import com.douglas.voxnav.feature.tutorial.enums.TutorialProgressStatus;
import com.douglas.voxnav.feature.tutorial.exception.TutorialAlreadyFinishedException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialHasNoStepsException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialNotFoundException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialProgressNotFoundException;
import com.douglas.voxnav.feature.tutorial.repository.TutorialProgressRepository;
import com.douglas.voxnav.feature.tutorial.repository.TutorialRepository;
import com.douglas.voxnav.feature.tutorial.repository.TutorialStepRepository;
import com.douglas.voxnav.feature.tutorial.service.TutorialService;
import com.douglas.voxnav.feature.vision.exception.InvalidImageFileException;
import com.douglas.voxnav.feature.vision.validator.ImageFileValidator;
import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssistantService {

    private static final int FIRST_STEP_ORDER = 1;
    private static final String DEFAULT_TARGET_LABEL = "Elemento";
    private static final int MAX_INSTRUCTION_LENGTH = 500;

    private final SessionService sessionService;
    private final SpeechService speechService;
    private final ImageFileValidator imageFileValidator;
    private final TutorialRepository tutorialRepository;
    private final TutorialStepRepository tutorialStepRepository;
    private final TutorialProgressRepository tutorialProgressRepository;
    private final TutorialService tutorialService;
    private final OverlayHintService overlayHintService;
    private final HistoryService historyService;
    private final AssistantVisionLocatorService assistantVisionLocatorService;

    @Transactional
    public AssistantGuidanceResponse ask(AssistantAskRequest request) {
        Session session = sessionService.findActiveById(request.sessionId());
        imageFileValidator.validate(request.screenshot());

        String question = speechService.transcribe(request.audio());
        historyService.record(session.getId(), HistoryEventType.ASSISTANT_QUESTION_ASKED, "Question: " + question);

        List<TutorialCatalogTutorialDto> catalog = buildCatalog();
        String base64Image = encodeToBase64(request.screenshot());
        GeminiTutorialLocationDecision decision = assistantVisionLocatorService.locateForAsk(
                question, request.screenshot().getContentType(), base64Image, catalog);

        Optional<Tutorial> tutorialOpt = Boolean.TRUE.equals(decision.matched())
                ? tutorialRepository.findByCode(decision.tutorialCode())
                : Optional.empty();

        if (tutorialOpt.isEmpty()) {
            if (Boolean.TRUE.equals(decision.matched())) {
                log.warn("Gemini returned unknown tutorialCode '{}' for session {}", decision.tutorialCode(), session.getId());
            }
            historyService.record(session.getId(), HistoryEventType.ASSISTANT_NO_MATCH, "No tutorial matched question: " + question);
            return unmatchedResponse(session.getId(), question, decision);
        }

        Tutorial tutorial = tutorialOpt.get();
        int totalSteps = countSteps(tutorial);
        int detectedStep = clampStep(decision.stepOrder(), totalSteps);

        TutorialProgressResponse progressResponse = tutorialProgressRepository
                .findBySessionIdAndTutorialIdAndStatus(session.getId(), tutorial.getId(), TutorialProgressStatus.IN_PROGRESS)
                .map(progress -> tutorialService.syncStep(progress.getId(), detectedStep))
                .orElseGet(() -> {
                    TutorialProgressResponse started = tutorialService.start(
                            StartTutorialRequest.builder().sessionId(session.getId()).tutorialCode(tutorial.getCode()).build());
                    return detectedStep == FIRST_STEP_ORDER ? started : tutorialService.syncStep(started.progressId(), detectedStep);
                });

        historyService.record(session.getId(), HistoryEventType.ASSISTANT_TUTORIAL_MATCHED,
                "Matched tutorial %s at step %d".formatted(tutorial.getCode(), progressResponse.currentStep().stepOrder()));

        OverlayHintResponse overlayHint = createOverlayHint(session.getId(), decision);
        historyService.record(session.getId(), HistoryEventType.ASSISTANT_STEP_LOCATED, "Overlay hint created for " + tutorial.getCode());

        return matchedResponse(session.getId(), question, decision, tutorial, progressResponse, overlayHint);
    }

    @Transactional
    public AssistantGuidanceResponse continueFlow(AssistantContinueRequest request) {
        TutorialProgress progress = tutorialProgressRepository.findById(request.progressId())
                .orElseThrow(() -> new TutorialProgressNotFoundException(request.progressId()));
        if (progress.getStatus() != TutorialProgressStatus.IN_PROGRESS) {
            throw new TutorialAlreadyFinishedException(progress.getId());
        }

        Session session = sessionService.findActiveById(progress.getSessionId());
        imageFileValidator.validate(request.screenshot());

        String confirmationText = resolveConfirmationText(request);

        Tutorial tutorial = tutorialRepository.findById(progress.getTutorialId())
                .orElseThrow(() -> new TutorialNotFoundException(progress.getTutorialId()));
        int totalSteps = countSteps(tutorial);
        List<TutorialStep> allSteps = tutorialStepRepository.findByTutorialIdOrderByStepOrderAsc(tutorial.getId());
        int expectedStepOrder = Math.min(progress.getCurrentStepOrder() + 1, totalSteps);
        TutorialStep expectedStep = allSteps.stream()
                .filter(step -> step.getStepOrder().equals(expectedStepOrder))
                .findFirst()
                .orElseThrow(() -> new TutorialHasNoStepsException(tutorial.getCode()));

        String base64Image = encodeToBase64(request.screenshot());
        GeminiTutorialLocationDecision decision = assistantVisionLocatorService.locateForContinue(
                tutorial, expectedStep, allSteps, request.screenshot().getContentType(), base64Image);

        if (!Boolean.TRUE.equals(decision.matched())) {
            historyService.record(session.getId(), HistoryEventType.ASSISTANT_NO_MATCH,
                    "Lost track of tutorial " + tutorial.getCode() + " during continue");
            return unmatchedResponse(session.getId(), confirmationText, decision);
        }

        int detectedStep = clampStep(decision.stepOrder(), totalSteps);
        TutorialProgressResponse progressResponse = tutorialService.syncStep(progress.getId(), detectedStep);

        historyService.record(session.getId(), HistoryEventType.ASSISTANT_TUTORIAL_MATCHED,
                "Continued tutorial %s at step %d".formatted(tutorial.getCode(), detectedStep));
        OverlayHintResponse overlayHint = createOverlayHint(session.getId(), decision);
        historyService.record(session.getId(), HistoryEventType.ASSISTANT_STEP_LOCATED, "Overlay hint created for " + tutorial.getCode());

        return matchedResponse(session.getId(), confirmationText, decision, tutorial, progressResponse, overlayHint);
    }

    private String resolveConfirmationText(AssistantContinueRequest request) {
        if (request.confirmationAudio() != null && !request.confirmationAudio().isEmpty()) {
            return speechService.transcribe(request.confirmationAudio());
        }
        return request.confirmationText();
    }

    private List<TutorialCatalogTutorialDto> buildCatalog() {
        return tutorialRepository.findAll().stream()
                .map(tutorial -> {
                    List<TutorialStep> steps = tutorialStepRepository.findByTutorialIdOrderByStepOrderAsc(tutorial.getId());
                    if (steps.isEmpty()) {
                        return null;
                    }
                    List<TutorialCatalogStepDto> stepDtos = steps.stream()
                            .map(step -> new TutorialCatalogStepDto(step.getStepOrder(), step.getInstruction()))
                            .toList();
                    return new TutorialCatalogTutorialDto(tutorial.getCode(), tutorial.getTitle(), tutorial.getDescription(), stepDtos);
                })
                .filter(dto -> dto != null)
                .toList();
    }

    private OverlayHintResponse createOverlayHint(String sessionId, GeminiTutorialLocationDecision decision) {
        String label = blankToDefault(decision.targetLabel(), DEFAULT_TARGET_LABEL);
        String instruction = truncate(blankToDefault(decision.spokenInstruction(), label), MAX_INSTRUCTION_LENGTH);

        CreateOverlayHintRequest overlayRequest = CreateOverlayHintRequest.builder()
                .sessionId(sessionId)
                .label(label)
                .instruction(instruction)
                .targetDescription(decision.targetDescription())
                .positionX(clampRatio(decision.highlightX()))
                .positionY(clampRatio(decision.highlightY()))
                .width(clampRatio(decision.highlightWidth()))
                .height(clampRatio(decision.highlightHeight()))
                .build();

        return overlayHintService.create(overlayRequest);
    }

    private AssistantGuidanceResponse matchedResponse(String sessionId, String transcribedQuestion,
                                                       GeminiTutorialLocationDecision decision, Tutorial tutorial,
                                                       TutorialProgressResponse progressResponse, OverlayHintResponse overlayHint) {
        return AssistantGuidanceResponse.builder()
                .sessionId(sessionId)
                .matched(true)
                .progressId(progressResponse.progressId())
                .tutorialCode(tutorial.getCode())
                .tutorialTitle(tutorial.getTitle())
                .step(progressResponse.currentStep())
                .transcribedQuestion(transcribedQuestion)
                .instructionSpeech(decision.spokenInstruction())
                .matchConfidence(decision.confidence())
                .overlayHint(overlayHint)
                .build();
    }

    private AssistantGuidanceResponse unmatchedResponse(String sessionId, String transcribedQuestion,
                                                         GeminiTutorialLocationDecision decision) {
        return AssistantGuidanceResponse.builder()
                .sessionId(sessionId)
                .matched(false)
                .transcribedQuestion(transcribedQuestion)
                .instructionSpeech(blankToDefault(decision.spokenInstruction(),
                        "Nao consegui entender qual passo voce precisa. Pode repetir a pergunta?"))
                .matchConfidence(decision.confidence())
                .build();
    }

    private int countSteps(Tutorial tutorial) {
        long totalSteps = tutorialStepRepository.countByTutorialId(tutorial.getId());
        if (totalSteps == 0) {
            throw new TutorialHasNoStepsException(tutorial.getCode());
        }
        return (int) totalSteps;
    }

    private int clampStep(Integer stepOrder, int totalSteps) {
        if (stepOrder == null) {
            return FIRST_STEP_ORDER;
        }
        return Math.min(Math.max(stepOrder, FIRST_STEP_ORDER), totalSteps);
    }

    private Double clampRatio(Double value) {
        if (value == null) {
            return 0.0;
        }
        return Math.min(Math.max(value, 0.0), 1.0);
    }

    private String blankToDefault(String value, String defaultValue) {
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    private String truncate(String value, int maxLength) {
        return value.length() > maxLength ? value.substring(0, maxLength) : value;
    }

    private String encodeToBase64(MultipartFile file) {
        try {
            return Base64.getEncoder().encodeToString(file.getBytes());
        } catch (IOException exception) {
            throw new InvalidImageFileException("Failed to read screenshot file content");
        }
    }
}
