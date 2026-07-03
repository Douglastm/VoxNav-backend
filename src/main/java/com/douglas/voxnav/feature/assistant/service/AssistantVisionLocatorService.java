package com.douglas.voxnav.feature.assistant.service;

import com.douglas.voxnav.feature.assistant.dto.internal.GeminiTutorialLocationDecision;
import com.douglas.voxnav.feature.assistant.dto.internal.TutorialCatalogStepDto;
import com.douglas.voxnav.feature.assistant.dto.internal.TutorialCatalogTutorialDto;
import com.douglas.voxnav.feature.assistant.exception.AssistantDecisionParseException;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiSchema;
import com.douglas.voxnav.feature.gemini.service.GeminiService;
import com.douglas.voxnav.feature.tutorial.entity.Tutorial;
import com.douglas.voxnav.feature.tutorial.entity.TutorialStep;
import com.douglas.voxnav.shared.util.PromptLoader;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AssistantVisionLocatorService {

    private static final String LOCATE_PROMPT_FILE = "gemini/assistant-locate-tutorial.txt";
    private static final String CONFIRM_PROMPT_FILE = "gemini/assistant-confirm-step.txt";

    private final GeminiService geminiService;
    private final PromptLoader promptLoader;
    private final ObjectMapper objectMapper;

    public GeminiTutorialLocationDecision locateForAsk(String question, String mimeType, String base64Image,
                                                        List<TutorialCatalogTutorialDto> catalog) {
        String prompt = promptLoader.load(LOCATE_PROMPT_FILE)
                .replace("{{USER_QUESTION}}", question)
                .replace("{{TUTORIAL_CATALOG_JSON}}", toJson(catalog));

        String rawDecision = geminiService.generateStructuredFromMedia(prompt, mimeType, base64Image, buildDecisionSchema());
        return parseDecision(rawDecision);
    }

    public GeminiTutorialLocationDecision locateForContinue(Tutorial tutorial, TutorialStep expectedStep,
                                                             List<TutorialStep> allSteps, String mimeType, String base64Image) {
        List<TutorialCatalogStepDto> steps = allSteps.stream()
                .map(step -> new TutorialCatalogStepDto(step.getStepOrder(), step.getInstruction()))
                .toList();

        String prompt = promptLoader.load(CONFIRM_PROMPT_FILE)
                .replace("{{EXPECTED_TUTORIAL_TITLE}}", tutorial.getTitle())
                .replace("{{EXPECTED_TUTORIAL_CODE}}", tutorial.getCode())
                .replace("{{EXPECTED_STEP_ORDER}}", String.valueOf(expectedStep.getStepOrder()))
                .replace("{{EXPECTED_STEP_INSTRUCTION}}", expectedStep.getInstruction())
                .replace("{{TUTORIAL_STEPS_JSON}}", toJson(steps));

        String rawDecision = geminiService.generateStructuredFromMedia(prompt, mimeType, base64Image, buildDecisionSchema());
        return parseDecision(rawDecision);
    }

    private GeminiTutorialLocationDecision parseDecision(String raw) {
        try {
            return objectMapper.readValue(raw, GeminiTutorialLocationDecision.class);
        } catch (JsonProcessingException exception) {
            throw new AssistantDecisionParseException("Failed to parse Gemini structured decision: " + exception.getMessage());
        }
    }

    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException exception) {
            throw new AssistantDecisionParseException("Failed to serialize tutorial catalog: " + exception.getMessage());
        }
    }

    private GeminiSchema buildDecisionSchema() {
        return GeminiSchema.builder()
                .type("OBJECT")
                .properties(Map.ofEntries(
                        Map.entry("matched", GeminiSchema.builder().type("BOOLEAN").build()),
                        Map.entry("tutorialCode", GeminiSchema.builder().type("STRING").build()),
                        Map.entry("stepOrder", GeminiSchema.builder().type("INTEGER").build()),
                        Map.entry("confidence", GeminiSchema.builder().type("NUMBER").build()),
                        Map.entry("targetLabel", GeminiSchema.builder().type("STRING").build()),
                        Map.entry("targetDescription", GeminiSchema.builder().type("STRING").build()),
                        Map.entry("highlightX", GeminiSchema.builder().type("NUMBER").build()),
                        Map.entry("highlightY", GeminiSchema.builder().type("NUMBER").build()),
                        Map.entry("highlightWidth", GeminiSchema.builder().type("NUMBER").build()),
                        Map.entry("highlightHeight", GeminiSchema.builder().type("NUMBER").build()),
                        Map.entry("spokenInstruction", GeminiSchema.builder().type("STRING").build())
                ))
                .required(List.of("matched", "tutorialCode", "stepOrder", "confidence", "targetLabel",
                        "targetDescription", "highlightX", "highlightY", "highlightWidth", "highlightHeight", "spokenInstruction"))
                .build();
    }
}
