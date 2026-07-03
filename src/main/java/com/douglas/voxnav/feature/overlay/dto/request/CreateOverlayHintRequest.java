package com.douglas.voxnav.feature.overlay.dto.request;

import com.douglas.voxnav.shared.validation.UuidValue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record CreateOverlayHintRequest(
        @NotBlank(message = "sessionId must not be blank")
        @UuidValue(message = "sessionId must be a valid UUID")
        String sessionId,

        @NotBlank(message = "label must not be blank")
        @Size(max = 150, message = "label must be at most 150 characters")
        String label,

        @NotBlank(message = "instruction must not be blank")
        @Size(max = 500, message = "instruction must be at most 500 characters")
        String instruction,

        @Size(max = 500, message = "targetDescription must be at most 500 characters")
        String targetDescription,

        @NotNull(message = "positionX must not be null")
        @DecimalMin(value = "0.0", message = "positionX must be between 0.0 and 1.0")
        @DecimalMax(value = "1.0", message = "positionX must be between 0.0 and 1.0")
        Double positionX,

        @NotNull(message = "positionY must not be null")
        @DecimalMin(value = "0.0", message = "positionY must be between 0.0 and 1.0")
        @DecimalMax(value = "1.0", message = "positionY must be between 0.0 and 1.0")
        Double positionY,

        @NotNull(message = "width must not be null")
        @DecimalMin(value = "0.0", message = "width must be between 0.0 and 1.0")
        @DecimalMax(value = "1.0", message = "width must be between 0.0 and 1.0")
        Double width,

        @NotNull(message = "height must not be null")
        @DecimalMin(value = "0.0", message = "height must be between 0.0 and 1.0")
        @DecimalMax(value = "1.0", message = "height must be between 0.0 and 1.0")
        Double height
) {
}
