package com.douglas.voxnav.feature.assistant.dto.response;

import com.douglas.voxnav.feature.overlay.dto.response.OverlayHintResponse;
import com.douglas.voxnav.feature.tutorial.dto.response.TutorialStepResponse;
import lombok.Builder;

@Builder
public record AssistantGuidanceResponse(
        String sessionId,
        boolean matched,
        String progressId,
        String tutorialCode,
        String tutorialTitle,
        TutorialStepResponse step,
        String transcribedQuestion,
        String instructionSpeech,
        Double matchConfidence,
        OverlayHintResponse overlayHint
) {
}
