package com.statov.agile.dto.release;

import com.statov.agile.constant.status.ReleaseStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ReleaseResponseDto {

    private Integer id;
    private String title;
    private String version;
    private String description;
    private ReleaseStatus status;
    private LocalDate startDate;
    private LocalDate endDate;

}
