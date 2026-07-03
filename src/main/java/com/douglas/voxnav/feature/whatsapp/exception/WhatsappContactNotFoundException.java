package com.douglas.voxnav.feature.whatsapp.exception;

import com.douglas.voxnav.shared.exception.BusinessException;

public class WhatsappContactNotFoundException extends BusinessException {

    public WhatsappContactNotFoundException(String contactId) {
        super("WhatsApp contact not found: " + contactId);
    }
}
