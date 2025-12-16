package com.statov.agile.dto.task;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDto {

    private Integer id;
    private String title;
    private String type;
    private String priority;
    private String sprintTitle;
    private String status;
    private String assignee;
    private String reporter;
    private String comments;

}
