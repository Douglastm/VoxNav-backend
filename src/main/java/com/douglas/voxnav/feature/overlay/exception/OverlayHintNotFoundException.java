package com.douglas.voxnav.feature.overlay.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class OverlayHintNotFoundException extends BusinessException {

    public OverlayHintNotFoundException(String overlayHintId) {
        super("Overlay hint not found: " + overlayHintId);
    }
}
