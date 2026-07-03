package com.douglas.voxnav.feature.gemini.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GeminiPart(
        String text,
        GeminiInlineData inlineData
) {
}
