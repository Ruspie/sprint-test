package com.example.sprint_test.validation;

import com.example.sprint_test.validation.impl.UpperCaseValidationImpl;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = UpperCaseValidationImpl.class)
@Target(value = ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface UpperCase {

    String message() default "Поле должно быть в ВЕРХНЕМ регистре";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
