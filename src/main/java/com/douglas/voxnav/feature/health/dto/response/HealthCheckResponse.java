package com.douglas.voxnav.feature.health.dto.response;

import com.douglas.voxnav.feature.health.enums.HealthStatus;
import java.time.OffsetDateTime;
import lombok.Builder;

@Builder
public record HealthCheckResponse(
        HealthStatus status,
        String details,
        OffsetDateTime checkedAt
) {
}
