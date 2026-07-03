package com.douglas.voxnav.feature.session.controller;

import com.douglas.voxnav.feature.session.dto.request.StartSessionRequest;
import com.douglas.voxnav.feature.session.dto.response.SessionResponse;
import com.douglas.voxnav.feature.session.service.SessionService;
import com.douglas.voxnav.shared.response.ApiResponse;
import com.douglas.voxnav.shared.validation.UuidValue;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Session")
@Validated
@RestController
@RequestMapping("/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @Operation(summary = "Start a new usage session for a device")
    @PostMapping
    public ResponseEntity<ApiResponse<SessionResponse>> start(@Valid @RequestBody StartSessionRequest request) {
        return ResponseEntity.ok(ApiResponse.of(sessionService.start(request)));
    }

    @Operation(summary = "Get a session by id")
    @GetMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<SessionResponse>> get(@PathVariable @UuidValue String sessionId) {
        return ResponseEntity.ok(ApiResponse.of(sessionService.get(sessionId)));
    }

    @Operation(summary = "Finish an active session")
    @PostMapping("/{sessionId}/finish")
    public ResponseEntity<ApiResponse<SessionResponse>> finish(@PathVariable @UuidValue String sessionId) {
        return ResponseEntity.ok(ApiResponse.of(sessionService.finish(sessionId)));
    }
}
