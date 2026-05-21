package com.example.sprint_test.validation;

import com.example.sprint_test.validation.impl.LowerCaseValidationImpl;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = LowerCaseValidationImpl.class)
@Target(value = ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LowerCase {

    String message() default "Поле должно быть в НИЖНЕМ регистре";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
