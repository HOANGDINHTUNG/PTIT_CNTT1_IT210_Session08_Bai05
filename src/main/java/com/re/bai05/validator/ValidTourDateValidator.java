package com.re.bai05.validator;

import com.re.bai05.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class ValidTourDateValidator implements ConstraintValidator<ValidTourDate, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {

        if (dto == null) {
            return true;
        }

        LocalDate startDate = dto.getStartDate();
        LocalDate endDate = dto.getEndDate();

        /*
         * Không xử lý null ở đây.
         * Null sẽ được bắt bởi @NotNull ở từng field.
         */
        if (startDate == null || endDate == null) {
            return true;
        }

        boolean valid = endDate.isAfter(startDate);

        if (!valid) {
            context.disableDefaultConstraintViolation();

            context.buildConstraintViolationWithTemplate(
                            "Ngày kết thúc phải sau ngày khởi hành"
                    ).addPropertyNode("endDate")
                    .addConstraintViolation();
        }

        return valid;
    }
}
