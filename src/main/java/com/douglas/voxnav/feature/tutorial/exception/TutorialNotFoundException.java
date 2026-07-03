package com.douglas.voxnav.feature.tutorial.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class TutorialNotFoundException extends BusinessException {

    public TutorialNotFoundException(String tutorialCode) {
        super("Tutorial not found: " + tutorialCode);
    }
}
