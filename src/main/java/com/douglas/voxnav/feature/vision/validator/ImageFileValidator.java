package com.douglas.voxnav.feature.vision.validator;

import com.douglas.voxnav.feature.vision.exception.InvalidImageFileException;
import java.util.Locale;
import java.util.Set;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class ImageFileValidator {

    private static final Set<String> SUPPORTED_CONTENT_TYPES = Set.of(
            "image/png", "image/jpeg", "image/webp", "image/heic", "image/heif"
    );

    private static final long MAX_SIZE_BYTES = 10L * 1024 * 1024;

    public void validate(MultipartFile imageFile) {
        if (imageFile == null || imageFile.isEmpty()) {
            throw new InvalidImageFileException("Image file must not be empty");
        }

        if (imageFile.getSize() > MAX_SIZE_BYTES) {
            throw new InvalidImageFileException("Image file exceeds the maximum allowed size of 10MB");
        }

        String contentType = imageFile.getContentType();
        if (contentType == null || !SUPPORTED_CONTENT_TYPES.contains(contentType.toLowerCase(Locale.ROOT))) {
            throw new InvalidImageFileException("Unsupported image format: " + contentType);
        }
    }
}
