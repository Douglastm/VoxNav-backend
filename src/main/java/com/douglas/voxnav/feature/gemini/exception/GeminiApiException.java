package com.douglas.voxnav.feature.gemini.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class GeminiApiException extends BusinessException {

    public GeminiApiException(String message) {
        super(message);
    }
}
