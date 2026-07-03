package com.douglas.voxnav.feature.assistant.controller;

import com.douglas.voxnav.feature.assistant.dto.request.AssistantAskRequest;
import com.douglas.voxnav.feature.assistant.dto.request.AssistantContinueRequest;
import com.douglas.voxnav.feature.assistant.dto.response.AssistantGuidanceResponse;
import com.douglas.voxnav.feature.assistant.service.AssistantService;
import com.douglas.voxnav.shared.response.ApiResponse;
import com.douglas.voxnav.shared.validation.UuidValue;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "Assistant")
@Validated
@RestController
@RequestMapping("/assistant")
@RequiredArgsConstructor
public class AssistantController {

    private final AssistantService assistantService;

    @Operation(summary = "Ask VoxNav a question with a voice recording and the current screenshot")
    @PostMapping(value = "/ask", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<AssistantGuidanceResponse>> ask(
            @RequestParam @NotBlank(message = "sessionId must not be blank") @UuidValue(message = "sessionId must be a valid UUID") String sessionId,
            @RequestParam("audio") MultipartFile audio,
            @RequestParam("screenshot") MultipartFile screenshot) {
        AssistantAskRequest request = new AssistantAskRequest(sessionId, audio, screenshot);
        return ResponseEntity.ok(ApiResponse.of(assistantService.ask(request)));
    }

    @Operation(summary = "Continue a guided tutorial with a new screenshot after user confirmation")
    @PostMapping(value = "/continue", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<AssistantGuidanceResponse>> continueFlow(
            @RequestParam @NotBlank(message = "progressId must not be blank") @UuidValue(message = "progressId must be a valid UUID") String progressId,
            @RequestParam("screenshot") MultipartFile screenshot,
            @RequestParam(value = "confirmationAudio", required = false) MultipartFile confirmationAudio,
            @RequestParam(value = "confirmationText", required = false) String confirmationText) {
        AssistantContinueRequest request = new AssistantContinueRequest(progressId, screenshot, confirmationAudio, confirmationText);
        return ResponseEntity.ok(ApiResponse.of(assistantService.continueFlow(request)));
    }
}
