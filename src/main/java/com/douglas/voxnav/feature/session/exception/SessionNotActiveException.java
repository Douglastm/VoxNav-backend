package com.douglas.voxnav.feature.session.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class SessionNotActiveException extends BusinessException {

    public SessionNotActiveException(String sessionId) {
        super("Session is not active: " + sessionId);
    }
}
