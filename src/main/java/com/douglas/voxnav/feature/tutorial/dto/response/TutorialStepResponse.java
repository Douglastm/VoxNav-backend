package com.douglas.voxnav.feature.tutorial.dto.response;

import lombok.Builder;

@Builder
public record TutorialStepResponse(
        Integer stepOrder,
        String instruction,
        Integer totalSteps,
        boolean lastStep
) {
}
