package com.douglas.voxnav.feature.gemini.service;

import com.douglas.voxnav.feature.gemini.dto.request.GeminiRequest;
import com.douglas.voxnav.feature.gemini.dto.request.GeminiSchema;
import com.douglas.voxnav.feature.gemini.dto.response.GeminiResponse;
import com.douglas.voxnav.feature.gemini.mapper.GeminiRequestMapper;
import com.douglas.voxnav.feature.gemini.parser.GeminiResponseParser;
import com.douglas.voxnav.shared.client.GeminiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GeminiService {

    @Value("${voxnav.gemini.model:gemini-2.5-flash}")
    private String model;

    private final GeminiClient geminiClient;
    private final GeminiRequestMapper geminiRequestMapper;
    private final GeminiResponseParser geminiResponseParser;

    public String generateFromPrompt(String promptText) {
        GeminiRequest request = geminiRequestMapper.toTextRequest(promptText);
        GeminiResponse response = geminiClient.generateContent(model, request);
        return geminiResponseParser.extractText(response);
    }

    public String generateFromMedia(String promptText, String mimeType, String base64Data) {
        GeminiRequest request = geminiRequestMapper.toMediaRequest(promptText, mimeType, base64Data);
        GeminiResponse response = geminiClient.generateContent(model, request);
        return geminiResponseParser.extractText(response);
    }

    public String generateStructuredFromMedia(String promptText, String mimeType, String base64Data, GeminiSchema responseSchema) {
        GeminiRequest request = geminiRequestMapper.toStructuredMediaRequest(promptText, mimeType, base64Data, responseSchema);
        GeminiResponse response = geminiClient.generateContent(model, request);
        return geminiResponseParser.extractText(response);
    }
}
