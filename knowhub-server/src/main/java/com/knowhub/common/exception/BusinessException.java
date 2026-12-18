package com.knowhub.common.exception;

import com.knowhub.common.result.ResultCode;

/**
 * 业务异常
 */
public class BusinessException extends RuntimeException {

    private final ResultCode resultCode;

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.resultCode = resultCode;
    }

    public BusinessException(String message) {
        super(message);
        this.resultCode = ResultCode.BAD_REQUEST;
    }

    public ResultCode getResultCode() {
        return resultCode;
    }
}
