package com.statov.agile.service;

import com.statov.agile.constant.ExceptionMessage;
import com.statov.agile.dto.task.TaskRequestDto;
import com.statov.agile.dto.task.TaskResponseDto;
import com.statov.agile.entity.SprintEntity;
import com.statov.agile.entity.TaskEntity;
import com.statov.agile.repository.SprintRepository;
import com.statov.agile.repository.TaskRepository;
import com.statov.agile.util.TaskConvertUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final SprintRepository sprintRepository;
    private final TaskRepository taskRepository;

    @Transactional
    public TaskResponseDto addTask(TaskRequestDto dto) {

        SprintEntity sprintEntity = sprintRepository.findById(dto.getSprintId())
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.SPRINT_NOT_FOUND_WITH_ID + dto.getSprintId()));

        TaskEntity taskEntity = TaskConvertUtil.convertToModel(dto);
        taskEntity.setSprintEntity(sprintEntity);
        TaskEntity saved = taskRepository.save(taskEntity);
        return TaskConvertUtil.convertToDto(saved);
    }

    public List<TaskResponseDto> getAllTasks() {
        Iterable<TaskEntity> tasks = taskRepository.findAll();
        return StreamSupport.stream(tasks.spliterator(), false)
                .map(TaskConvertUtil::convertToDto)
                .toList();
    }

    @Transactional
    public TaskResponseDto updateTask(Integer id, TaskRequestDto dto) {
        TaskEntity taskEntity = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.TASK_NOT_FOUND_WITH_ID + id));

        taskEntity.setTitle(dto.getTitle());
        taskEntity.setType(dto.getType());
        taskEntity.setPriority(dto.getPriority());
        taskEntity.setStatus(dto.getStatus());
        taskEntity.setAssignee(dto.getAssignee());
        taskEntity.setReporter(dto.getReporter());
        taskEntity.setComments(dto.getComments());

        TaskEntity saved = taskRepository.save(taskEntity);
        return TaskConvertUtil.convertToDto(saved);
    }

    @Transactional
    public void deleteTask(Integer id) {
        TaskEntity taskEntity = taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(ExceptionMessage.TASK_NOT_FOUND_WITH_ID + id));
        taskRepository.deleteById(id);
    }

}
