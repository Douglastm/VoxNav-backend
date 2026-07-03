package com.douglas.voxnav.feature.vision.service;

import com.douglas.voxnav.feature.gemini.service.GeminiService;
import com.douglas.voxnav.feature.vision.exception.InvalidImageFileException;
import com.douglas.voxnav.feature.vision.validator.ImageFileValidator;
import com.douglas.voxnav.shared.util.PromptLoader;
import java.io.IOException;
import java.util.Base64;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class VisionService {

    private static final String SCREENSHOT_ANALYSIS_PROMPT_FILE = "gemini/screenshot-analysis.txt";

    private final GeminiService geminiService;
    private final PromptLoader promptLoader;
    private final ImageFileValidator imageFileValidator;

    public String analyzeScreenshot(MultipartFile imageFile) {
        imageFileValidator.validate(imageFile);

        String prompt = promptLoader.load(SCREENSHOT_ANALYSIS_PROMPT_FILE);
        String base64Image = encodeToBase64(imageFile);

        return geminiService.generateFromMedia(prompt, imageFile.getContentType(), base64Image);
    }

    private String encodeToBase64(MultipartFile imageFile) {
        try {
            return Base64.getEncoder().encodeToString(imageFile.getBytes());
        } catch (IOException exception) {
            throw new InvalidImageFileException("Failed to read image file content");
        }
    }
}
