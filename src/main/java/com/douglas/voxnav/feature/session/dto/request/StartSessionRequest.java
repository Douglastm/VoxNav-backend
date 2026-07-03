package com.douglas.voxnav.feature.session.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record StartSessionRequest(
        @NotBlank(message = "deviceId must not be blank")
        @Size(max = 100, message = "deviceId must be at most 100 characters")
        String deviceId
) {
}
