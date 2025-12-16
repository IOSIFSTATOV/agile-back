package com.statov.agile.validation.aop.sprint;

import com.statov.agile.dto.sprint.SprintRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SprintDatesValidator implements ConstraintValidator<ValidateSprintDates, SprintRequestDto> {

    @Override
    public boolean isValid(SprintRequestDto dto, ConstraintValidatorContext context) {
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Start date cannot be after end date")
                    .addPropertyNode("startDate")
                    .addConstraintViolation();
            return false;
        }
        return true;
    }

}
