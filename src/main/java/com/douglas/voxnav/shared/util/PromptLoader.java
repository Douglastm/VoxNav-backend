package com.douglas.voxnav.shared.util;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;

@Component
public class PromptLoader {

    private static final String PROMPTS_BASE_PATH = "prompts/";

    private final Map<String, String> promptCache = new ConcurrentHashMap<>();

    public String load(String promptFileName) {
        return promptCache.computeIfAbsent(promptFileName, this::readPromptFile);
    }

    private String readPromptFile(String promptFileName) {
        ClassPathResource resource = new ClassPathResource(PROMPTS_BASE_PATH + promptFileName);
        try {
            return StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new UncheckedIOException("Failed to load prompt file: " + promptFileName, exception);
        }
    }
}
