package com.douglas.voxnav.shared.response;

import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record ErrorResponse(
        OffsetDateTime timestamp,
        Integer status,
        String error,
        String message
) {
}
