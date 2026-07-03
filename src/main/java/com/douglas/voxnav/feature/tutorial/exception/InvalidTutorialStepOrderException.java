package com.douglas.voxnav.feature.tutorial.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class InvalidTutorialStepOrderException extends BusinessException {

    public InvalidTutorialStepOrderException(String tutorialCode, int detectedStepOrder, int totalSteps) {
        super("Detected step order %d is out of range for tutorial %s (1..%d)"
                .formatted(detectedStepOrder, tutorialCode, totalSteps));
    }
}
