package com.douglas.voxnav.feature.session.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class SessionNotFoundException extends BusinessException {

    public SessionNotFoundException(String sessionId) {
        super("Session not found: " + sessionId);
    }
}
