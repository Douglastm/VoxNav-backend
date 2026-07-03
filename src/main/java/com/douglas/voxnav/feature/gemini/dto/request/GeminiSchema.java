package com.douglas.voxnav.feature.gemini.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GeminiSchema(
        String type,
        String description,
        Map<String, GeminiSchema> properties,
        GeminiSchema items,
        List<String> required,
        @JsonProperty("enum") List<String> enumValues
) {
}
