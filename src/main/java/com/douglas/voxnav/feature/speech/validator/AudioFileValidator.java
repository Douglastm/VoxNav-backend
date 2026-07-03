package com.douglas.voxnav.feature.speech.validator;

import com.douglas.voxnav.feature.speech.exception.InvalidAudioFileException;
import java.util.Locale;
import java.util.Set;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class AudioFileValidator {

    private static final Set<String> SUPPORTED_CONTENT_TYPES = Set.of(
            "audio/mpeg", "audio/mp3", "audio/wav", "audio/x-wav",
            "audio/ogg", "audio/aac", "audio/flac", "audio/webm", "audio/mp4"
    );

    private static final long MAX_SIZE_BYTES = 20L * 1024 * 1024;

    public void validate(MultipartFile audioFile) {
        if (audioFile == null || audioFile.isEmpty()) {
            throw new InvalidAudioFileException("Audio file must not be empty");
        }

        if (audioFile.getSize() > MAX_SIZE_BYTES) {
            throw new InvalidAudioFileException("Audio file exceeds the maximum allowed size of 20MB");
        }

        String contentType = audioFile.getContentType();
        if (contentType == null || !SUPPORTED_CONTENT_TYPES.contains(contentType.toLowerCase(Locale.ROOT))) {
            throw new InvalidAudioFileException("Unsupported audio format: " + contentType);
        }
    }
}
