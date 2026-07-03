package com.douglas.voxnav.feature.overlay.controller;

import com.douglas.voxnav.feature.overlay.dto.request.CreateOverlayHintRequest;
import com.douglas.voxnav.feature.overlay.dto.response.OverlayHintResponse;
import com.douglas.voxnav.feature.overlay.service.OverlayHintService;
import com.douglas.voxnav.shared.response.ApiResponse;
import com.douglas.voxnav.shared.validation.UuidValue;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Overlay")
@Validated
@RestController
@RequestMapping("/overlay/hints")
@RequiredArgsConstructor
public class OverlayHintController {

    private final OverlayHintService overlayHintService;

    @Operation(summary = "Create a visual overlay hint for a session")
    @PostMapping
    public ResponseEntity<ApiResponse<OverlayHintResponse>> create(@Valid @RequestBody CreateOverlayHintRequest request) {
        return ResponseEntity.ok(ApiResponse.of(overlayHintService.create(request)));
    }

    @Operation(summary = "List overlay hints created for a session")
    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<ApiResponse<List<OverlayHintResponse>>> getBySession(@PathVariable @UuidValue String sessionId) {
        return ResponseEntity.ok(ApiResponse.of(overlayHintService.getBySession(sessionId)));
    }

    @Operation(summary = "Get an overlay hint by id")
    @GetMapping("/{overlayHintId}")
    public ResponseEntity<ApiResponse<OverlayHintResponse>> get(@PathVariable @UuidValue String overlayHintId) {
        return ResponseEntity.ok(ApiResponse.of(overlayHintService.get(overlayHintId)));
    }

    @Operation(summary = "Remove an overlay hint")
    @DeleteMapping("/{overlayHintId}")
    public ResponseEntity<Void> delete(@PathVariable @UuidValue String overlayHintId) {
        overlayHintService.delete(overlayHintId);
        return ResponseEntity.noContent().build();
    }
}
