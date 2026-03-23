package org.example.validation.carsharing;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RentStatusValidator implements ConstraintValidator<ValidRentStatus, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context){
        if (value == null){
            return true;
        }
        for (RentStatus rentStatus : RentStatus.values()) {
            if (rentStatus.name().equals(value)){
                return true;
            }
        }
        return false;
    }
}
