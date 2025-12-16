package com.statov.agile.controller;

import com.statov.agile.constant.ValidationMessage;
import com.statov.agile.dto.release.ReleaseRequestDto;
import com.statov.agile.dto.release.ReleaseResponseDto;
import com.statov.agile.dto.release.ReleaseVersionDto;
import com.statov.agile.service.ReleaseService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/releases")
@RequiredArgsConstructor
public class ReleaseController {

    private final ReleaseService releaseService;

    @PostMapping
    public ResponseEntity<ReleaseResponseDto> addRelease(
            @Validated
            @RequestBody ReleaseRequestDto dto) {
        ReleaseResponseDto saved = releaseService.addRelease(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<ReleaseResponseDto> getAllReleases() {
        return this.releaseService.getAllReleases();
    }

    @GetMapping("/versions")
    public List<ReleaseVersionDto> getAllReleaseVersions() {
        return releaseService.getAllReleases()
                .stream()
                .map(r -> new ReleaseVersionDto(r.getId(), r.getVersion()))
                .toList();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateRelease(
            @Min(value = 0, message = ValidationMessage.ID_CANNOT_BE_LESS_THAN_0)
            @PathVariable Integer id,
            @Validated
            @RequestBody ReleaseRequestDto dto) {
        releaseService.updateRelease(id, dto);
        return ResponseEntity.status(HttpStatus.RESET_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRelease(
            @Min(value = 0, message = ValidationMessage.ID_CANNOT_BE_LESS_THAN_0)
            @PathVariable Integer id) {
        releaseService.deleteRelease(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
