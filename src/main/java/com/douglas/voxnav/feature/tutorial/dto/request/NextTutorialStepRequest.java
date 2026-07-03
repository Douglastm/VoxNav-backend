package com.douglas.voxnav.feature.tutorial.dto.request;

import com.douglas.voxnav.shared.validation.UuidValue;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record NextTutorialStepRequest(
        @NotBlank(message = "progressId must not be blank")
        @UuidValue(message = "progressId must be a valid UUID")
        String progressId
) {
}
