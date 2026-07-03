package com.douglas.voxnav.feature.health.service;

import com.douglas.voxnav.feature.health.dto.response.HealthCheckResponse;
import com.douglas.voxnav.feature.health.entity.HealthCheckLog;
import com.douglas.voxnav.feature.health.enums.HealthStatus;
import com.douglas.voxnav.feature.health.mapper.HealthCheckMapper;
import com.douglas.voxnav.feature.health.repository.HealthCheckLogRepository;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.List;
import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class HealthCheckService {

    private static final int VALIDATION_TIMEOUT_SECONDS = 2;
    private static final String UP_DETAILS = "Database reachable";

    private final DataSource dataSource;
    private final HealthCheckLogRepository healthCheckLogRepository;
    private final HealthCheckMapper healthCheckMapper;
    private final Clock clock;

    @Transactional
    public HealthCheckResponse check() {
        HealthStatus status;
        String details;

        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(VALIDATION_TIMEOUT_SECONDS)) {
                status = HealthStatus.UP;
                details = UP_DETAILS;
            } else {
                status = HealthStatus.DOWN;
                details = "Database connection is not valid";
            }
        } catch (SQLException exception) {
            log.warn("Health check database ping failed: {}", exception.getMessage());
            status = HealthStatus.DOWN;
            details = exception.getMessage();
        }

        HealthCheckLog logEntry = HealthCheckLog.builder()
                .status(status)
                .details(details)
                .checkedAt(OffsetDateTime.now(clock))
                .build();
        HealthCheckLog saved = healthCheckLogRepository.save(logEntry);

        return healthCheckMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<HealthCheckResponse> getHistory() {
        return healthCheckMapper.toResponseList(healthCheckLogRepository.findTop20ByOrderByCheckedAtDesc());
    }
}
