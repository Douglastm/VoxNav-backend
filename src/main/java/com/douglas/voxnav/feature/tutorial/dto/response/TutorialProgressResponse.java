package com.douglas.voxnav.feature.tutorial.dto.response;

import com.douglas.voxnav.feature.tutorial.enums.TutorialProgressStatus;
import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record TutorialProgressResponse(
        String progressId,
        String tutorialCode,
        String tutorialTitle,
        TutorialProgressStatus status,
        TutorialStepResponse currentStep,
        OffsetDateTime startedAt,
        OffsetDateTime finishedAt
) {
}
