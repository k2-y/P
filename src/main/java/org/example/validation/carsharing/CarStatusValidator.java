package org.example.validation.carsharing;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CarStatusValidator implements ConstraintValidator<ValidCarStatus, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context){
        if (value == null){
            return true;
        }
        for (CarStatus status : CarStatus.values()){
            if (status.name().equals(value)){
                return true;
            }
        }
        return false;
    }

}
