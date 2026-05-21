package com.example.sprint_test.validation.impl;

import com.example.sprint_test.validation.LowerCase;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LowerCaseValidationImpl implements ConstraintValidator<LowerCase, String> {

    @Override
    public boolean isValid(String fieldValue, ConstraintValidatorContext constraintValidatorContext) {
        if (fieldValue == null) return false;

        return fieldValue.equals(fieldValue.toLowerCase());
    }

}
