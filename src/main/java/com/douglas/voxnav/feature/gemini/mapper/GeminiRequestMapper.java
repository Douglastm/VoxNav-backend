package com.douglas.voxnav.feature.gemini.mapper;

import com.douglas.voxnav.feature.gemini.dto.request.GeminiContent;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiGenerationConfig;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiInlineData;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiPart;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiRequest;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiSchema;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class GeminiRequestMapper {

    private static final String USER_ROLE = "user";
    private static final String JSON_MIME_TYPE = "application/json";
    private static final double DEFAULT_TEMPERATURE = 0.2;
    private static final double STRUCTURED_TEMPERATURE = 0.0;
    private static final int DEFAULT_MAX_OUTPUT_TOKENS = 2048;

    public GeminiRequest toTextRequest(String promptText) {
        GeminiGenerationConfig config = defaultGenerationConfig();
        return buildRequest(config, GeminiPart.builder().text(promptText).build());
    }

    public GeminiRequest toMediaRequest(String promptText, String mimeType, String base64Data) {
        GeminiGenerationConfig config = defaultGenerationConfig();
        return buildRequest(config, textPart(promptText), mediaPart(mimeType, base64Data));
    }

    public GeminiRequest toStructuredMediaRequest(String promptText, String mimeType, String base64Data, GeminiSchema responseSchema) {
        GeminiGenerationConfig config = GeminiGenerationConfig.builder()
                .temperature(STRUCTURED_TEMPERATURE)
                .maxOutputTokens(DEFAULT_MAX_OUTPUT_TOKENS)
                .responseMimeType(JSON_MIME_TYPE)
                .responseSchema(responseSchema)
                .build();
        return buildRequest(config, textPart(promptText), mediaPart(mimeType, base64Data));
    }

    private GeminiPart textPart(String promptText) {
        return GeminiPart.builder().text(promptText).build();
    }

    private GeminiPart mediaPart(String mimeType, String base64Data) {
        return GeminiPart.builder()
                .inlineData(GeminiInlineData.builder().mimeType(mimeType).data(base64Data).build())
                .build();
    }

    private GeminiGenerationConfig defaultGenerationConfig() {
        return GeminiGenerationConfig.builder()
                .temperature(DEFAULT_TEMPERATURE)
                .maxOutputTokens(DEFAULT_MAX_OUTPUT_TOKENS)
                .build();
    }

    private GeminiRequest buildRequest(GeminiGenerationConfig generationConfig, GeminiPart... parts) {
        GeminiContent content = GeminiContent.builder()
                .role(USER_ROLE)
                .parts(List.of(parts))
                .build();

        return GeminiRequest.builder()
                .contents(List.of(content))
                .generationConfig(generationConfig)
                .build();
    }
}
