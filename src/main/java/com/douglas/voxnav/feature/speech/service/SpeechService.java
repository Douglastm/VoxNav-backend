package com.douglas.voxnav.feature.speech.service;

import com.douglas.voxnav.feature.gemini.service.GeminiService;
import com.douglas.voxnav.feature.speech.exception.InvalidAudioFileException;
import com.douglas.voxnav.feature.speech.validator.AudioFileValidator;
import com.douglas.voxnav.shared.util.PromptLoader;
import java.io.IOException;
import java.util.Base64;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class SpeechService {

    private static final String TRANSCRIPTION_PROMPT_FILE = "gemini/audio-transcription.txt";

    private final GeminiService geminiService;
    private final PromptLoader promptLoader;
    private final AudioFileValidator audioFileValidator;

    public String transcribe(MultipartFile audioFile) {
        audioFileValidator.validate(audioFile);

        String prompt = promptLoader.load(TRANSCRIPTION_PROMPT_FILE);
        String base64Audio = encodeToBase64(audioFile);

        return geminiService.generateFromMedia(prompt, audioFile.getContentType(), base64Audio);
    }

    private String encodeToBase64(MultipartFile audioFile) {
        try {
            return Base64.getEncoder().encodeToString(audioFile.getBytes());
        } catch (IOException exception) {
            throw new InvalidAudioFileException("Failed to read audio file content");
        }
    }
}
