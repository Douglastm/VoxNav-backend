package com.douglas.voxnav.feature.tutorial.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class TutorialHasNoStepsException extends BusinessException {

    public TutorialHasNoStepsException(String tutorialCode) {
        super("Tutorial has no steps configured: " + tutorialCode);
    }
}
