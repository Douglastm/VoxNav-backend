package com.douglas.voxnav.feature.whatsapp.dto.request;

import com.douglas.voxnav.shared.validation.UuidValue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record CreateWhatsappContactRequest(
        @NotBlank(message = "sessionId must not be blank")
        @UuidValue(message = "sessionId must be a valid UUID")
        String sessionId,

        @NotBlank(message = "name must not be blank")
        @Size(max = 150, message = "name must be at most 150 characters")
        String name,

        @NotBlank(message = "phoneNumber must not be blank")
        @Pattern(regexp = "^\\+?[0-9]{8,15}$", message = "phoneNumber must contain 8 to 15 digits, with an optional leading +")
        String phoneNumber
) {
}
