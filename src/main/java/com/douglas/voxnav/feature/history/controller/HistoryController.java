package com.douglas.voxnav.feature.history.controller;

import com.douglas.voxnav.feature.history.dto.response.HistoryEntryResponse;
import com.douglas.voxnav.feature.history.service.HistoryService;
import com.douglas.voxnav.shared.response.ApiResponse;
import com.douglas.voxnav.shared.validation.UuidValue;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "History")
@Validated
@RestController
@RequestMapping("/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @Operation(summary = "List history entries for a session, most recent first")
    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<ApiResponse<List<HistoryEntryResponse>>> getBySession(@PathVariable @UuidValue String sessionId) {
        return ResponseEntity.ok(ApiResponse.of(historyService.getBySession(sessionId)));
    }
}
