package com.restaurant.b5.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TourCodeValidator implements ConstraintValidator<TourCode, String> {

    private static final String TOUR_CODE_REGEX = "^(VN|INT)_[0-9]{5}$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        return value.matches(TOUR_CODE_REGEX);
    }
}

