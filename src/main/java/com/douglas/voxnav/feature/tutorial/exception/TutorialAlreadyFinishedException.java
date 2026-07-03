package com.douglas.voxnav.feature.tutorial.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class TutorialAlreadyFinishedException extends BusinessException {

    public TutorialAlreadyFinishedException(String progressId) {
        super("Tutorial progress is already finished: " + progressId);
    }
}
