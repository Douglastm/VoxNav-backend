package com.douglas.voxnav.feature.tutorial.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class TutorialProgressNotFoundException extends BusinessException {

    public TutorialProgressNotFoundException(String progressId) {
        super("Tutorial progress not found: " + progressId);
    }
}
