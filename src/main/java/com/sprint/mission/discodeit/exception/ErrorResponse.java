package com.sprint.mission.discodeit.exception;

import lombok.Getter;

import java.util.List;

@Getter
public class ErrorResponse {

    private final String code;
    private final String message;
    private final List<ValidationError> details;

    public ErrorResponse(ErrorCode errorCode, List<ValidationError> details) {
        this.code = errorCode.name();
        this.message = errorCode.getMessage();
        this.details = details;
    }

    public ErrorResponse(ErrorCode errorCode) {
        this(errorCode, List.of());
    }
}
