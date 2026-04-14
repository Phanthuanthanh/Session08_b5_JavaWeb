package com.restaurant.b5.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Constraint(validatedBy = TourCodeValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface TourCode {
    String message() default "Mã tour phải theo định dạng VN_12345 hoặc INT_12345";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

