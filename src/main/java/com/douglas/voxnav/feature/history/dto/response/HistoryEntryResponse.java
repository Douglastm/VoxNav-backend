package com.douglas.voxnav.feature.history.dto.response;

import com.douglas.voxnav.feature.history.enums.HistoryEventType;
import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record HistoryEntryResponse(
        String id,
        String sessionId,
        HistoryEventType eventType,
        String description,
        OffsetDateTime occurredAt
) {
}
