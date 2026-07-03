package com.douglas.voxnav.feature.gemini.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import lombok.Builder;

@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record GeminiResponse(
        List<GeminiCandidate> candidates,
        GeminiPromptFeedback promptFeedback
) {
}
