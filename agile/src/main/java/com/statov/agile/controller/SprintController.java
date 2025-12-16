package com.statov.agile.controller;

import com.statov.agile.constant.ValidationMessage;
import com.statov.agile.dto.sprint.SprintRequestDto;
import com.statov.agile.dto.sprint.SprintResponseDto;
import com.statov.agile.dto.sprint.SprintTitleDto;
import com.statov.agile.service.SprintService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sprints")
@RequiredArgsConstructor
public class SprintController {

    private final SprintService sprintService;

    @PostMapping
    public ResponseEntity<SprintResponseDto> addSprint(
            @Validated
            @RequestBody SprintRequestDto dto) {
        SprintResponseDto saved = sprintService.addSprint(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<SprintResponseDto> getAllSprints() {
        return this.sprintService.getAllSprints();
    }

    @GetMapping("/titles")
    public List<SprintTitleDto> getAllSprintTitles() {
        return sprintService.getAllSprints()
                .stream()
                .map(r -> new SprintTitleDto(r.getId(), r.getTitle()))
                .toList();
    }

    @PutMapping("/{id}")
    public ResponseEntity<SprintResponseDto> updateSprints(
            @Min(value = 0, message = ValidationMessage.ID_CANNOT_BE_LESS_THAN_0)
            @PathVariable Integer id,
            @Validated
            @RequestBody SprintRequestDto dto) {
        SprintResponseDto updated = sprintService.updateSprint(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSprints(
            @Min(value = 0, message = ValidationMessage.ID_CANNOT_BE_LESS_THAN_0)
            @PathVariable Integer id) {
        sprintService.deleteSprint(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
