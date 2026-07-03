package com.douglas.voxnav.feature.tutorial.dto.request;

import com.douglas.voxnav.shared.validation.UuidValue;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record StartTutorialRequest(
        @NotBlank(message = "sessionId must not be blank")
        @UuidValue(message = "sessionId must be a valid UUID")
        String sessionId,

        @NotBlank(message = "tutorialCode must not be blank")
        String tutorialCode
) {
}
