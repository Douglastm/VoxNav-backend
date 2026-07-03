package com.douglas.voxnav.feature.gemini.parser;

import com.douglas.voxnav.feature.gemini.dto.response.GeminiCandidate;
import com.douglas.voxnav.feature.gemini.dto.response.GeminiResponse;
import com.douglas.voxnav.feature.gemini.exception.GeminiApiException;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

@Component
public class GeminiResponseParser {

    public String extractText(GeminiResponse response) {
        if (response == null || CollectionUtils.isEmpty(response.candidates())) {
            String blockReason = response == null || response.promptFeedback() == null
                    ? null
                    : response.promptFeedback().blockReason();
            throw new GeminiApiException(blockReason != null
                    ? "Gemini blocked the request: " + blockReason
                    : "Gemini returned no candidates");
        }

        GeminiCandidate candidate = response.candidates().get(0);
        if (candidate.content() == null || CollectionUtils.isEmpty(candidate.content().parts())) {
            throw new GeminiApiException("Gemini returned an empty content");
        }

        String text = candidate.content().parts().stream()
                .map(part -> part.text())
                .filter(Objects::nonNull)
                .collect(Collectors.joining())
                .strip();

        if (text.isEmpty()) {
            throw new GeminiApiException("Gemini returned an empty response text");
        }

        return text;
    }
}
