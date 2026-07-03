package com.douglas.voxnav.feature.session.dto.response;

import com.douglas.voxnav.feature.session.enums.SessionStatus;
import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record SessionResponse(
        String id,
        String deviceId,
        SessionStatus status,
        OffsetDateTime startedAt,
        OffsetDateTime finishedAt
) {
}
