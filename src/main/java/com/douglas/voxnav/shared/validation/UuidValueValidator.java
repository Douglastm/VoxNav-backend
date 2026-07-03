package com.douglas.voxnav.shared.validation;

import com.douglas.voxnav.shared.util.UUIDUtil;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UuidValueValidator implements ConstraintValidator<UuidValue, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value == null || value.isBlank() || UUIDUtil.isValid(value);
    }
}
