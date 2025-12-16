package com.statov.agile.dto.task;

import com.statov.agile.constant.ValidationMessage;
import com.statov.agile.validation.aop.sprint.ValidateSprintDates;
import com.statov.agile.validation.group.Step1;
import com.statov.agile.validation.group.Step2;
import com.statov.agile.validation.group.Step3;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@GroupSequence({Step1.class, Step2.class, Step3.class, TaskRequestDto.class})
public class TaskRequestDto {

    @NotBlank(message = ValidationMessage.TITLE_IS_REQUIRED, groups = Step1.class)
    @Size(max = 50, message = ValidationMessage.TITLE_MUST_NOT_EXCEED_50_CHARACTERS, groups = Step2.class)
    private String title;

    @NotBlank(message = ValidationMessage.TYPE_IS_REQUIRED, groups = Step1.class)
    private String type;

    private String priority;

    @Min(value = 0, message = ValidationMessage.SPRINT_ID_CANNOT_BE_LESS_THAN_0, groups = Step1.class)
    private Integer sprintId;

    private String status;

    private String assignee;

    @NotBlank(message = ValidationMessage.REPORTER_IS_REQUIRED, groups = Step1.class)
    private String reporter;

    @NotBlank(message = ValidationMessage.COMMENT_IS_REQUIRED, groups = Step1.class)
    @Size(max = 500, message = ValidationMessage.COMMENTS_MUST_NOT_EXCEED_500_CHARACTERS, groups = Step2.class)
    private String comments;
}
