package com.statov.agile.util;

import com.statov.agile.constant.status.ReleaseStatus;
import com.statov.agile.dto.release.ReleaseRequestDto;
import com.statov.agile.dto.release.ReleaseResponseDto;
import com.statov.agile.entity.ReleaseEntity;
import com.statov.agile.entity.ReleaseStatusEntity;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ReleaseConvertUtil {

    public static ReleaseResponseDto convertToDto(ReleaseEntity entity) {
        return new ReleaseResponseDto(
                entity.getId(),
                entity.getTitle(),
                entity.getVersion(),
                entity.getDescription(),
                ReleaseStatus.valueOf(entity.getStatus().getName()),
                entity.getStartDate(),
                entity.getEndDate()
        );
    }

    public static ReleaseEntity convertToModel(ReleaseRequestDto dto, ReleaseStatusEntity status) {
        return new ReleaseEntity(
                dto.getTitle(),
                dto.getVersion(),
                dto.getDescription(),
                status,
                dto.getStartDate(),
                dto.getEndDate()
        );
    }

}
