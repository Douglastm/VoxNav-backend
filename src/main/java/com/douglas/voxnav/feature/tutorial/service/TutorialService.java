package com.douglas.voxnav.feature.tutorial.service;

import com.douglas.voxnav.feature.history.enums.HistoryEventType;
import com.douglas.voxnav.feature.history.service.HistoryService;
import com.douglas.voxnav.feature.session.entity.Session;
import com.douglas.voxnav.feature.session.service.SessionService;
import com.douglas.voxnav.feature.tutorial.dto.request.FinishTutorialRequest;
import com.douglas.voxnav.feature.tutorial.dto.request.NextTutorialStepRequest;
import com.douglas.voxnav.feature.tutorial.dto.request.StartTutorialRequest;
import com.douglas.voxnav.feature.tutorial.dto.response.TutorialProgressResponse;
import com.douglas.voxnav.feature.tutorial.dto.response.TutorialStepResponse;
import com.douglas.voxnav.feature.tutorial.entity.Tutorial;
import com.douglas.voxnav.feature.tutorial.entity.TutorialProgress;
import com.douglas.voxnav.feature.tutorial.entity.TutorialStep;
import com.douglas.voxnav.feature.tutorial.enums.TutorialProgressStatus;
import com.douglas.voxnav.feature.tutorial.exception.TutorialAlreadyFinishedException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialAlreadyInProgressException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialHasNoStepsException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialNotFoundException;
import com.douglas.voxnav.feature.tutorial.exception.InvalidTutorialStepOrderException;
import com.douglas.voxnav.feature.tutorial.exception.TutorialProgressNotFoundException;
import com.douglas.voxnav.feature.tutorial.mapper.TutorialMapper;
import com.douglas.voxnav.feature.tutorial.repository.TutorialProgressRepository;
import com.douglas.voxnav.feature.tutorial.repository.TutorialRepository;
import com.douglas.voxnav.feature.tutorial.repository.TutorialStepRepository;
import java.time.Clock;
import java.time.OffsetDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TutorialService {

    private static final int FIRST_STEP_ORDER = 1;

    private final TutorialRepository tutorialRepository;
    private final TutorialStepRepository tutorialStepRepository;
    private final TutorialProgressRepository tutorialProgressRepository;
    private final TutorialMapper tutorialMapper;
    private final SessionService sessionService;
    private final HistoryService historyService;
    private final Clock clock;

    @Transactional
    public TutorialProgressResponse start(StartTutorialRequest request) {
        Session session = sessionService.findActiveById(request.sessionId());
        Tutorial tutorial = findTutorialByCode(request.tutorialCode());
        int totalSteps = countSteps(tutorial);

        if (tutorialProgressRepository.existsBySessionIdAndTutorialIdAndStatus(
                session.getId(), tutorial.getId(), TutorialProgressStatus.IN_PROGRESS)) {
            throw new TutorialAlreadyInProgressException(session.getId(), tutorial.getCode());
        }

        TutorialProgress progress = TutorialProgress.builder()
                .sessionId(session.getId())
                .tutorialId(tutorial.getId())
                .currentStepOrder(FIRST_STEP_ORDER)
                .status(TutorialProgressStatus.IN_PROGRESS)
                .startedAt(OffsetDateTime.now(clock))
                .build();
        TutorialProgress saved = tutorialProgressRepository.save(progress);

        historyService.record(session.getId(), HistoryEventType.TUTORIAL_STARTED,
                "Started tutorial " + tutorial.getCode());

        TutorialStep firstStep = findStep(tutorial, FIRST_STEP_ORDER);
        return buildResponse(saved, tutorial, firstStep, totalSteps);
    }

    @Transactional
    public TutorialProgressResponse next(NextTutorialStepRequest request) {
        TutorialProgress progress = findProgressById(request.progressId());
        if (progress.getStatus() != TutorialProgressStatus.IN_PROGRESS) {
            throw new TutorialAlreadyFinishedException(progress.getId());
        }

        Tutorial tutorial = findTutorialById(progress.getTutorialId());
        int totalSteps = countSteps(tutorial);

        if (progress.getCurrentStepOrder() < totalSteps) {
            progress.setCurrentStepOrder(progress.getCurrentStepOrder() + 1);
            progress = tutorialProgressRepository.save(progress);
            historyService.record(progress.getSessionId(), HistoryEventType.TUTORIAL_STEP_ADVANCED,
                    "Advanced to step %d of tutorial %s".formatted(progress.getCurrentStepOrder(), tutorial.getCode()));
        }

        TutorialStep currentStep = findStep(tutorial, progress.getCurrentStepOrder());
        return buildResponse(progress, tutorial, currentStep, totalSteps);
    }

    @Transactional
    public TutorialProgressResponse finish(FinishTutorialRequest request) {
        TutorialProgress progress = findProgressById(request.progressId());
        Tutorial tutorial = findTutorialById(progress.getTutorialId());
        int totalSteps = countSteps(tutorial);

        if (progress.getStatus() == TutorialProgressStatus.IN_PROGRESS) {
            progress.setStatus(TutorialProgressStatus.COMPLETED);
            progress.setFinishedAt(OffsetDateTime.now(clock));
            progress = tutorialProgressRepository.save(progress);

            historyService.record(progress.getSessionId(), HistoryEventType.TUTORIAL_FINISHED,
                    "Finished tutorial " + tutorial.getCode());
        }

        TutorialStep currentStep = findStep(tutorial, progress.getCurrentStepOrder());
        return buildResponse(progress, tutorial, currentStep, totalSteps);
    }

    @Transactional
    public TutorialProgressResponse syncStep(String progressId, int detectedStepOrder) {
        TutorialProgress progress = findProgressById(progressId);
        if (progress.getStatus() != TutorialProgressStatus.IN_PROGRESS) {
            throw new TutorialAlreadyFinishedException(progress.getId());
        }

        Tutorial tutorial = findTutorialById(progress.getTutorialId());
        int totalSteps = countSteps(tutorial);

        if (detectedStepOrder < FIRST_STEP_ORDER || detectedStepOrder > totalSteps) {
            throw new InvalidTutorialStepOrderException(tutorial.getCode(), detectedStepOrder, totalSteps);
        }

        if (!progress.getCurrentStepOrder().equals(detectedStepOrder)) {
            progress.setCurrentStepOrder(detectedStepOrder);
            progress = tutorialProgressRepository.save(progress);
            historyService.record(progress.getSessionId(), HistoryEventType.TUTORIAL_STEP_SYNCED,
                    "Synced to step %d of tutorial %s based on visual detection".formatted(detectedStepOrder, tutorial.getCode()));
        }

        TutorialStep currentStep = findStep(tutorial, progress.getCurrentStepOrder());
        return buildResponse(progress, tutorial, currentStep, totalSteps);
    }

    private TutorialProgressResponse buildResponse(TutorialProgress progress, Tutorial tutorial, TutorialStep step, int totalSteps) {
        boolean lastStep = step.getStepOrder() >= totalSteps;
        TutorialStepResponse stepResponse = tutorialMapper.toStepResponse(step, totalSteps, lastStep);
        return tutorialMapper.toProgressResponse(progress, tutorial.getCode(), tutorial.getTitle(), stepResponse);
    }

    private int countSteps(Tutorial tutorial) {
        long totalSteps = tutorialStepRepository.countByTutorialId(tutorial.getId());
        if (totalSteps == 0) {
            throw new TutorialHasNoStepsException(tutorial.getCode());
        }
        return (int) totalSteps;
    }

    private Tutorial findTutorialByCode(String code) {
        return tutorialRepository.findByCode(code)
                .orElseThrow(() -> new TutorialNotFoundException(code));
    }

    private Tutorial findTutorialById(String tutorialId) {
        return tutorialRepository.findById(tutorialId)
                .orElseThrow(() -> new TutorialNotFoundException(tutorialId));
    }

    private TutorialStep findStep(Tutorial tutorial, int stepOrder) {
        return tutorialStepRepository.findByTutorialIdAndStepOrder(tutorial.getId(), stepOrder)
                .orElseThrow(() -> new TutorialHasNoStepsException(tutorial.getCode()));
    }

    private TutorialProgress findProgressById(String progressId) {
        return tutorialProgressRepository.findById(progressId)
                .orElseThrow(() -> new TutorialProgressNotFoundException(progressId));
    }
}
