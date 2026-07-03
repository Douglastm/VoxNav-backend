package com.douglas.voxnav.feature.overlay.dto.response;

import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record OverlayHintResponse(
        String id,
        String sessionId,
        String label,
        String instruction,
        String targetDescription,
        Double positionX,
        Double positionY,
        Double width,
        Double height,
        OffsetDateTime createdAt
) {
}
