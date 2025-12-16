package com.statov.agile.validation.aop.release;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ReleaseDatesValidator.class)
public @interface ValidatesReleaseDates {

    String message() default "Start date cannot be after end date";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
