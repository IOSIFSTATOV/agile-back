package com.statov.agile.util;

import com.statov.agile.dto.task.TaskRequestDto;
import com.statov.agile.dto.task.TaskResponseDto;
import com.statov.agile.entity.TaskEntity;

public class TaskConvertUtil {

    public static TaskResponseDto convertToDto(TaskEntity model) {
        return new TaskResponseDto(
                model.getId(),
                model.getTitle(),
                model.getType(),
                model.getPriority(),
                model.getSprintEntity().getTitle(),
                model.getStatus(),
                model.getAssignee(),
                model.getReporter(),
                model.getComments()
        );
    }

    public static TaskEntity convertToModel(TaskRequestDto dto) {
        return new TaskEntity(
                dto.getTitle(),
                dto.getType(),
                dto.getPriority(),
                dto.getStatus(),
                dto.getAssignee(),
                dto.getReporter(),
                dto.getComments()
        );
    }

}
