package com.statov.agile.dto.sprint;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class SprintResponseDto {

    private Integer id;
    private String title;
    private String description;
    private String releaseVersion;
    private LocalDate startDate;
    private LocalDate endDate;

}
