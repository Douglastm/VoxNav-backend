package com.douglas.voxnav.feature.gemini.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record GeminiCandidate(
        GeminiResponseContent content,
        String finishReason
) {
}
