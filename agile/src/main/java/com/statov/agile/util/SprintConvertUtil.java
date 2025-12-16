package com.statov.agile.util;

import com.statov.agile.dto.sprint.SprintRequestDto;
import com.statov.agile.dto.sprint.SprintResponseDto;
import com.statov.agile.entity.SprintEntity;

public class SprintConvertUtil {

    public static SprintResponseDto convertToDto(SprintEntity model) {
        return new SprintResponseDto(
                model.getId(),
                model.getTitle(),
                model.getDescription(),
                model.getReleaseEntity().getVersion(),
                model.getStartDate(),
                model.getEndDate()
        );
    }

    public static SprintEntity convertToModel(SprintRequestDto dto) {
        return new SprintEntity(
                dto.getTitle(),
                dto.getDescription(),
                dto.getStartDate(),
                dto.getEndDate()
        );
    }

}
