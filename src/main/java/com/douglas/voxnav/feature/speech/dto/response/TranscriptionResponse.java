package com.douglas.voxnav.feature.speech.dto.response;

import lombok.Builder;

@Builder
public record TranscriptionResponse(
        String transcription
) {
}
