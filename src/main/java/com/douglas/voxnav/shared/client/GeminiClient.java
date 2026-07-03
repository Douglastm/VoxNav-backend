package com.douglas.voxnav.shared.client;

import com.douglas.voxnav.feature.gemini.dto.request.GeminiRequest;
import com.douglas.voxnav.feature.gemini.dto.response.GeminiResponse;
import com.douglas.voxnav.feature.gemini.exception.GeminiApiException;
import java.net.URI;
import java.time.Duration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientException;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class GeminiClient {

    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(30);

    private final WebClient webClient;

    @Value("${voxnav.gemini.base-url:https://generativelanguage.googleapis.com/v1beta}")
    private String baseUrl;

    @Value("${voxnav.gemini.api-key:}")
    private String apiKey;

    public GeminiClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public GeminiResponse generateContent(String model, GeminiRequest request) {
        URI uri = UriComponentsBuilder.fromUriString(baseUrl)
                .path("/models/{model}:generateContent")
                .queryParam("key", apiKey)
                .buildAndExpand(model)
                .toUri();

        try {
            return webClient.post()
                    .uri(uri)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(GeminiResponse.class)
                    .block(REQUEST_TIMEOUT);
        } catch (WebClientException | IllegalStateException exception) {
            throw new GeminiApiException("Failed to call Gemini API: " + exception.getMessage());
        }
    }
}
