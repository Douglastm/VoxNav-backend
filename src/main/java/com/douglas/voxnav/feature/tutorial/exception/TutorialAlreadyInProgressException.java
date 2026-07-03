package com.douglas.voxnav.feature.tutorial.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class TutorialAlreadyInProgressException extends BusinessException {

    public TutorialAlreadyInProgressException(String sessionId, String tutorialCode) {
        super("Tutorial %s is already in progress for session %s".formatted(tutorialCode, sessionId));
    }
}
