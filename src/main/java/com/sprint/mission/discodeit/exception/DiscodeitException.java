package com.sprint.mission.discodeit.exception;

import lombok.Getter;

@Getter
public class DiscodeitException extends RuntimeException {

    private final ErrorCode errorCode;

    public DiscodeitException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    public DiscodeitException(ErrorCode errorCode) {
        this(errorCode, null);
    }
}
