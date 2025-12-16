package com.statov.agile.service;

import com.statov.agile.constant.ExceptionMessage;
import com.statov.agile.constant.ValidationMessage;
import com.statov.agile.constant.status.ReleaseStatus;
import com.statov.agile.dto.release.ReleaseStatusDto;
import com.statov.agile.entity.ReleaseStatusEntity;
import com.statov.agile.exception.DuplicateResourceException;
import com.statov.agile.repository.ReleaseStatusRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReleaseStatusService {

    private final ReleaseStatusRepository releaseStatusRepository;

    @Transactional
    public void addReleaseStatus(ReleaseStatusDto dto) {
        Optional<ReleaseStatusEntity> oReleaseStatus = releaseStatusRepository.findByName(dto.getName());
        if (oReleaseStatus.isPresent()) {
            throw new DuplicateResourceException(ExceptionMessage.RELEASE_STATUS_ALREADY_EXISTS + dto.getName());
        }

        ReleaseStatusEntity releaseStatus = new ReleaseStatusEntity(dto.getName());
        releaseStatusRepository.save(releaseStatus);

    }

    public List<ReleaseStatusDto> getAll() {
        List<ReleaseStatusEntity> entities = releaseStatusRepository.findAll();
        return entities.stream()
                .map(e -> new ReleaseStatusDto(e.getId(), e.getName()))
                .toList();
    }


    public ReleaseStatusEntity getByName(ReleaseStatus status) {
        Optional<ReleaseStatusEntity> oReleaseStatus = releaseStatusRepository.findByName(status.name());
        if (oReleaseStatus.isPresent()) {
            return oReleaseStatus.get();
        }
        throw new EntityNotFoundException(ValidationMessage.RELEASE_STATUS_NOT_FOUND + status.name());
    }

}
