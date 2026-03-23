package org.example.validation.tasks;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TaskStatusValidator.class)
public @interface ValidTaskStatus {

    String message() default "Статус может быть только: IN_PROGRESS, DONE";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
