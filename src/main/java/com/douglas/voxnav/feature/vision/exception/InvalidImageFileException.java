package com.douglas.voxnav.feature.vision.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class InvalidImageFileException extends BusinessException {

    public InvalidImageFileException(String message) {
        super(message);
    }
}
