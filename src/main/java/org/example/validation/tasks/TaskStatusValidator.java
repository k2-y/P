package org.example.validation.tasks;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class TaskStatusValidator implements ConstraintValidator<ValidTaskStatus, String> {

    private final List<String> allowedStatuses = List.of("IN_PROGRESS", "DONE");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return allowedStatuses.contains(value.toUpperCase());
    }
}
