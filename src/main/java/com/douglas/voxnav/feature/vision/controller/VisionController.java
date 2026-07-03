package com.douglas.voxnav.feature.vision.controller;

import com.douglas.voxnav.feature.vision.dto.response.ScreenshotAnalysisResponse;
import com.douglas.voxnav.feature.vision.service.VisionService;
import com.douglas.voxnav.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "Vision")
@RestController
@RequestMapping("/vision")
@RequiredArgsConstructor
public class VisionController {

    private final VisionService visionService;

    @Operation(summary = "Analyze a screenshot using Gemini to describe its UI elements")
    @PostMapping(value = "/screenshot-analyses", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<ScreenshotAnalysisResponse>> analyze(@RequestParam("image") MultipartFile image) {
        String analysis = visionService.analyzeScreenshot(image);
        ScreenshotAnalysisResponse response = ScreenshotAnalysisResponse.builder()
                .analysis(analysis)
                .build();
        return ResponseEntity.ok(ApiResponse.of(response));
    }
}
