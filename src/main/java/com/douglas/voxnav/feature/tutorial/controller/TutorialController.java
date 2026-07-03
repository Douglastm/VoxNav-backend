package com.douglas.voxnav.feature.tutorial.controller;

import com.douglas.voxnav.feature.tutorial.dto.request.FinishTutorialRequest;
import com.douglas.voxnav.feature.tutorial.dto.request.NextTutorialStepRequest;
import com.douglas.voxnav.feature.tutorial.dto.request.StartTutorialRequest;
import com.douglas.voxnav.feature.tutorial.dto.response.TutorialProgressResponse;
import com.douglas.voxnav.feature.tutorial.service.TutorialService;
import com.douglas.voxnav.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Tutorial")
@RestController
@RequestMapping("/tutorial")
@RequiredArgsConstructor
public class TutorialController {

    private final TutorialService tutorialService;

    @Operation(summary = "Start a tutorial for an active session")
    @PostMapping("/start")
    public ResponseEntity<ApiResponse<TutorialProgressResponse>> start(@Valid @RequestBody StartTutorialRequest request) {
        return ResponseEntity.ok(ApiResponse.of(tutorialService.start(request)));
    }

    @Operation(summary = "Advance to the next tutorial step")
    @PostMapping("/next")
    public ResponseEntity<ApiResponse<TutorialProgressResponse>> next(@Valid @RequestBody NextTutorialStepRequest request) {
        return ResponseEntity.ok(ApiResponse.of(tutorialService.next(request)));
    }

    @Operation(summary = "Finish a tutorial in progress")
    @PostMapping("/finish")
    public ResponseEntity<ApiResponse<TutorialProgressResponse>> finish(@Valid @RequestBody FinishTutorialRequest request) {
        return ResponseEntity.ok(ApiResponse.of(tutorialService.finish(request)));
    }
}
