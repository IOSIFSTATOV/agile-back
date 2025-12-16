package com.statov.agile.service;

import com.statov.agile.constant.ExceptionMessage;
import com.statov.agile.dto.release.ReleaseRequestDto;
import com.statov.agile.dto.release.ReleaseResponseDto;
import com.statov.agile.entity.ReleaseEntity;
import com.statov.agile.entity.ReleaseStatusEntity;
import com.statov.agile.exception.DuplicateResourceException;
import com.statov.agile.repository.ReleaseRepository;
import com.statov.agile.util.ReleaseConvertUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class ReleaseService {

    private final ReleaseRepository releaseRepository;
    private final ReleaseStatusService releaseStatusService;

    @Transactional
    public ReleaseResponseDto addRelease(ReleaseRequestDto dto) {
        if (releaseRepository.existsByVersion(dto.getVersion())) {
            throw new DuplicateResourceException(ExceptionMessage.RELEASE_ALREADY_EXISTS + dto.getVersion());
        }
        ReleaseStatusEntity status = releaseStatusService.getByName(dto.getStatus());
        ReleaseEntity releaseEntity = ReleaseConvertUtil.convertToModel(dto, status);
        ReleaseEntity savedReleaseEntity = releaseRepository.save(releaseEntity);
        return ReleaseConvertUtil.convertToDto(savedReleaseEntity);
    }

    public List<ReleaseResponseDto> getAllReleases() {
        Iterable<ReleaseEntity> releases = releaseRepository.findAll();
        return StreamSupport
                .stream(releases.spliterator(), false)
                .map(ReleaseConvertUtil::convertToDto)
                .toList();
    }

    @Transactional
    public void updateRelease(Integer id, ReleaseRequestDto dto) {
        ReleaseEntity releaseEntity = releaseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.RELEASE_NOT_FOUND_WITH_ID + id));

        ReleaseStatusEntity status = releaseStatusService.getByName(dto.getStatus());

        releaseEntity.setTitle(dto.getTitle());
        releaseEntity.setVersion(dto.getVersion());
        releaseEntity.setDescription(dto.getDescription());
        releaseEntity.setStatus(status);
        releaseEntity.setStartDate(dto.getStartDate());
        releaseEntity.setEndDate(dto.getEndDate());

        releaseRepository.save(releaseEntity);
    }

    @Transactional
    public void deleteRelease(Integer id) {
        ReleaseEntity releaseEntity = releaseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.RELEASE_NOT_FOUND_WITH_ID + id));
        releaseRepository.delete(releaseEntity);
    }

}
