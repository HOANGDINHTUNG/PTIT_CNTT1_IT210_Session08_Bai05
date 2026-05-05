package com.re.bai05.validator;


import com.re.bai05.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;

public class ValidTourPriceValidator implements ConstraintValidator<ValidTourPrice, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) {
            return true;
        }

        BigDecimal adultPrice = dto.getAdultPrice();
        BigDecimal childPrice = dto.getChildPrice();

        /*
         * Không xử lý null ở đây.
         * Null sẽ được bắt bởi @NotNull ở từng field.
         */
        if (adultPrice == null || childPrice == null) {
            return true;
        }

        boolean valid = childPrice.compareTo(adultPrice) <= 0;

        if (!valid) {
            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate(
                            "Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn"
                    ).addPropertyNode("childPrice")
                    .addConstraintViolation();
        }

        return valid;
    }
}
