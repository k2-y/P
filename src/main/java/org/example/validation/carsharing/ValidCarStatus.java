package org.example.validation.carsharing;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CarStatusValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCarStatus {
    String message() default "Некорректный статус машины";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
