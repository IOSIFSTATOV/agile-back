package com.statov.agile.service;

import com.statov.agile.constant.ExceptionMessage;
import com.statov.agile.dto.sprint.SprintRequestDto;
import com.statov.agile.dto.sprint.SprintResponseDto;
import com.statov.agile.entity.ReleaseEntity;
import com.statov.agile.entity.SprintEntity;
import com.statov.agile.exception.InvalidStateException;
import com.statov.agile.repository.ReleaseRepository;
import com.statov.agile.repository.SprintRepository;
import com.statov.agile.util.SprintConvertUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class SprintService {

    private final SprintRepository sprintRepository;
    private final ReleaseRepository releaseRepository;

    @Transactional
    public SprintResponseDto addSprint(SprintRequestDto dto) {
        ReleaseEntity releaseEntity = releaseRepository.findById(dto.getReleaseId())
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.RELEASE_NOT_FOUND_WITH_ID + dto.getReleaseId()));
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new InvalidStateException(ExceptionMessage.START_DATE_CANNOT_BE_AFTER_END_DATE);
        }
        SprintEntity sprintEntity = SprintConvertUtil.convertToModel(dto);
        sprintEntity.setReleaseEntity(releaseEntity);
        SprintEntity saved = sprintRepository.save(sprintEntity);
        return SprintConvertUtil.convertToDto(saved);
    }

    public List<SprintResponseDto> getAllSprints() {
        Iterable<SprintEntity> sprints = sprintRepository.findAll();
        return StreamSupport.stream(sprints.spliterator(), false)
                .map(SprintConvertUtil::convertToDto)
                .toList();
    }

    @Transactional
    public SprintResponseDto updateSprint(Integer id, SprintRequestDto dto) {
        SprintEntity sprintEntity = sprintRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.SPRINT_NOT_FOUND_WITH_ID + id));
        sprintEntity.setTitle(dto.getTitle());
        sprintEntity.setDescription(dto.getDescription());
        sprintEntity.setStartDate(dto.getStartDate());
        sprintEntity.setEndDate(dto.getEndDate());

        SprintEntity saved = sprintRepository.save(sprintEntity);
        return SprintConvertUtil.convertToDto(saved);
    }

    @Transactional
    public void deleteSprint(Integer id) {
        boolean isPresent = sprintRepository.existsById(id);
        if (isPresent) {
            sprintRepository.deleteById(id);
            return;
        }
        throw new EntityNotFoundException(ExceptionMessage.SPRINT_NOT_FOUND_WITH_ID + id);
    }

}
