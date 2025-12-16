package com.statov.agile.validation.aop.release;

import com.statov.agile.dto.release.ReleaseRequestDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ReleaseDatesValidator implements ConstraintValidator<ValidatesReleaseDates, ReleaseRequestDto> {

    @Override
    public boolean isValid(ReleaseRequestDto dto, ConstraintValidatorContext context) {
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
