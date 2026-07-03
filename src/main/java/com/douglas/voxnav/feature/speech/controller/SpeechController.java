package com.douglas.voxnav.feature.speech.controller;

import com.douglas.voxnav.feature.speech.dto.response.TranscriptionResponse;
import com.douglas.voxnav.feature.speech.service.SpeechService;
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

@Tag(name = "Speech")
@RestController
@RequestMapping("/speech")
@RequiredArgsConstructor
public class SpeechController {

    private final SpeechService speechService;

    @Operation(summary = "Transcribe an audio file into text using Gemini")
    @PostMapping(value = "/transcriptions", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<TranscriptionResponse>> transcribe(@RequestParam("audio") MultipartFile audio) {
        String transcription = speechService.transcribe(audio);
        TranscriptionResponse response = TranscriptionResponse.builder()
                .transcription(transcription)
                .build();
        return ResponseEntity.ok(ApiResponse.of(response));
    }
}
