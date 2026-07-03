package com.douglas.voxnav.feature.assistant.dto.internal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record GeminiTutorialLocationDecision(
        Boolean matched,
        String tutorialCode,
        Integer stepOrder,
        Double confidence,
        String targetLabel,
        String targetDescription,
        Double highlightX,
        Double highlightY,
        Double highlightWidth,
        Double highlightHeight,
        String spokenInstruction
) {
}
