package com.douglas.voxnav.feature.speech.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class InvalidAudioFileException extends BusinessException {

    public InvalidAudioFileException(String message) {
        super(message);
    }
}
