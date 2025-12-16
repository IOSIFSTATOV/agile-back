package com.statov.agile.controller;

import com.statov.agile.constant.ValidationMessage;
import com.statov.agile.dto.task.TaskRequestDto;
import com.statov.agile.dto.task.TaskResponseDto;
import com.statov.agile.service.TaskService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping()
    public ResponseEntity<TaskResponseDto> addTask(
            @Validated
            @RequestBody TaskRequestDto dto) {
        TaskResponseDto saved = taskService.addTask(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<TaskResponseDto> getAllTasks() {
        return this.taskService.getAllTasks();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(
            @Min(value = 0, message = ValidationMessage.ID_CANNOT_BE_LESS_THAN_0)
            @PathVariable Integer id,
            @Validated
            @RequestBody TaskRequestDto dto) {
        TaskResponseDto updated = taskService.updateTask(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @Min(value = 0, message = ValidationMessage.ID_CANNOT_BE_LESS_THAN_0)
            @PathVariable Integer id) {
        taskService.deleteTask(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
