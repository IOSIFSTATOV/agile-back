package com.statov.agile.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ValidationMessage {

    public static final String VALIDATION_FAILED_INVALID_INPUT_PARAMETER = "Validation failed: invalid input parameter.";
    public static final String ID_CANNOT_BE_LESS_THAN_0 = "ID cannot be less than 0.";
    public static final String TITLE_MUST_NOT_EXCEED_50_CHARACTERS = "Title must not exceed 50 characters.";
    public static final String TITLE_IS_REQUIRED = "Title is required.";
    public static final String NAME_IS_REQUIRED = "Name is required.";
    public static final String VERSION_IS_REQUIRED = "Version is required.";
    public static final String DESCRIPTION_MUST_NOT_EXCEED_500_CHARACTERS = "Description must not exceed 500 characters.";
    public static final String START_DATE_IS_REQUIRED = "Start date is required.";
    public static final String END_DATE_IS_REQUIRED = "End date is required.";
    public static final String END_DATE_CANNOT_BE_IN_THE_PAST = "End date cannot be in the past.";
    public static final String TYPE_IS_REQUIRED = "Type is required.";
    public static final String SPRINT_IS_REQUIRED = "Sprint is required.";
    public static final String REPORTER_IS_REQUIRED = "Reporter is required.";
    public static final String COMMENT_IS_REQUIRED = "Comment is required.";
    public static final String COMMENTS_MUST_NOT_EXCEED_500_CHARACTERS = "Comments must not exceed 500 characters";
    public static final String RELEASE_ID_CANNOT_BE_LESS_THAN_0 = " Release ID cannot be less than 0.";
    public static final String SPRINT_ID_CANNOT_BE_LESS_THAN_0 = " Sprint ID cannot be less than 0.";

    public static final String RELEASE_STATUS_NOT_FOUND = "Release status not found: ";

}
