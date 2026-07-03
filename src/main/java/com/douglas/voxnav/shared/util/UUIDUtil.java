package com.douglas.voxnav.shared.util;

import java.util.UUID;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UUIDUtil {

    public String generate() {
        return UUID.randomUUID().toString();
    }

    public boolean isValid(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }

        try {
            UUID.fromString(value);
            return true;
        } catch (IllegalArgumentException exception) {
            return false;
        }
    }
}
