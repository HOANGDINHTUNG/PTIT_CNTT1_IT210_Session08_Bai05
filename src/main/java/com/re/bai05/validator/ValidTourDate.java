package com.re.bai05.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidTourDateValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTourDate {

    String message() default "Ngày kết thúc phải sau ngày khởi hành";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}