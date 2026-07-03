package com.douglas.voxnav.feature.assistant.dto.request;

import org.springframework.web.multipart.MultipartFile;

public record AssistantContinueRequest(
        String progressId,
        MultipartFile screenshot,
        MultipartFile confirmationAudio,
        String confirmationText
) {
}
