package com.re.bai05.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = ValidTourCodeValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidTourCode {

    String message() default "Mã tour phải có dạng VN_12345 hoặc INT_12345";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}