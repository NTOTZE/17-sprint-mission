package com.sprint.mission.discodeit.exception;

public class CommonException extends ApplicationException {

    public CommonException(CommonErrorCode errorCode, Throwable cause) {
        super(errorCode, cause);
    }
}