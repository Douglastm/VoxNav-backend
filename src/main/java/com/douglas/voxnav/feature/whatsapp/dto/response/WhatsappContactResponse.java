package com.douglas.voxnav.feature.whatsapp.dto.response;

import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record WhatsappContactResponse(
        String id,
        String sessionId,
        String name,
        String phoneNumber,
        OffsetDateTime createdAt
) {
}
