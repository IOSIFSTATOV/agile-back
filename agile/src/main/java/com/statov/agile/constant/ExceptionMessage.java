package com.statov.agile.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ExceptionMessage {

    public static final String RELEASE_NOT_FOUND_WITH_ID = "Release not found with id: ";
    public static final String SPRINT_NOT_FOUND_WITH_ID = "Sprint not found with id: ";
    public static final String START_DATE_CANNOT_BE_AFTER_RELEASE_DATE = "Start date cannot be after release date";
    public static final String START_DATE_CANNOT_BE_AFTER_END_DATE = "Start date cannot be after end date";
    public static final String RELEASE_ALREADY_EXISTS = "Release with version already exists: ";
    public static final String RELEASE_STATUS_ALREADY_EXISTS = "Release status already exists: ";
    public static final String TASK_NOT_FOUND_WITH_ID = "Task not found with id: ";

}
