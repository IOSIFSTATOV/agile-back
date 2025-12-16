package com.statov.agile.dto.release;

import com.statov.agile.constant.ValidationMessage;
import com.statov.agile.constant.status.ReleaseStatus;
import com.statov.agile.validation.aop.release.ValidatesReleaseDates;
import com.statov.agile.validation.group.Step1;
import com.statov.agile.validation.group.Step2;
import com.statov.agile.validation.group.Step3;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@ValidatesReleaseDates(groups = Step3.class)
@GroupSequence({Step1.class, Step2.class, Step3.class, ReleaseRequestDto.class})
public class ReleaseRequestDto {

    @NotBlank(message = ValidationMessage.TITLE_IS_REQUIRED, groups = Step1.class)
    @Size(max = 50, message = ValidationMessage.TITLE_MUST_NOT_EXCEED_50_CHARACTERS, groups = Step2.class)
    private String title;

    @NotBlank(message = ValidationMessage.VERSION_IS_REQUIRED, groups = Step1.class)
    private String version;

    @Size(max = 500, message = ValidationMessage.DESCRIPTION_MUST_NOT_EXCEED_500_CHARACTERS, groups = Step1.class)
    private String description;

    private ReleaseStatus status;

    @NotNull(message = ValidationMessage.START_DATE_IS_REQUIRED, groups = Step1.class)
    private LocalDate startDate;

    @NotNull(message = ValidationMessage.END_DATE_IS_REQUIRED, groups = Step1.class)
    @FutureOrPresent(message = ValidationMessage.END_DATE_CANNOT_BE_IN_THE_PAST, groups = Step2.class)
    private LocalDate endDate;
}
