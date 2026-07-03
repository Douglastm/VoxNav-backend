package com.douglas.voxnav.feature.assistant.dto.request;

import org.springframework.web.multipart.MultipartFile;

public record AssistantAskRequest(
        String sessionId,
        MultipartFile audio,
        MultipartFile screenshot
) {
}
