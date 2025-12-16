package com.statov.agile.controller;

import com.statov.agile.dto.release.ReleaseStatusDto;
import com.statov.agile.service.ReleaseStatusService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/release_status")
@RequiredArgsConstructor
public class ReleaseStatusController {

    private final ReleaseStatusService releaseStatusService;

    @PostMapping
    public void addReleaseStatus(@Valid @RequestBody ReleaseStatusDto dto) {
        releaseStatusService.addReleaseStatus(dto);
    }

    @GetMapping
    public List<ReleaseStatusDto> getAll() {
        return this.releaseStatusService.getAll();
    }

}
