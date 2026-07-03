package com.douglas.voxnav.feature.health.controller;

import com.douglas.voxnav.feature.health.dto.response.HealthCheckResponse;
import com.douglas.voxnav.feature.health.service.HealthCheckService;
import com.douglas.voxnav.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Health")
@RestController
@RequestMapping("/health")
@RequiredArgsConstructor
public class HealthController {

    private final HealthCheckService healthCheckService;

    @Operation(summary = "Run a live health check and return the current application status")
    @GetMapping
    public ResponseEntity<ApiResponse<HealthCheckResponse>> check() {
        return ResponseEntity.ok(ApiResponse.of(healthCheckService.check()));
    }

    @Operation(summary = "List the most recent health check results")
    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<HealthCheckResponse>>> history() {
        return ResponseEntity.ok(ApiResponse.of(healthCheckService.getHistory()));
    }
}
