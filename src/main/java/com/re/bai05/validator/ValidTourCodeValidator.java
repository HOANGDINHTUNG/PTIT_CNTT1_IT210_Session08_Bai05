package com.re.bai05.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidTourCodeValidator implements ConstraintValidator<ValidTourCode, String> {

    private static final String TOUR_CODE_REGEX = "^(VN_|INT_)\\d{5}$";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        /*
         * Best Practice:
         * Null hoặc blank nên để @NotBlank xử lý.
         * Validator này chỉ kiểm tra đúng định dạng mã tour.
         */
        if (value == null || value.isBlank()) {
            return true;
        }

        return value.matches(TOUR_CODE_REGEX);
    }
}