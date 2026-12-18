package com.knowhub.common.exception;

import com.knowhub.common.result.Result;
import com.knowhub.common.result.ResultCode;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 处理业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessException(
            BusinessException e
    ) {
        ResultCode resultCode = e.getResultCode();

        return ResponseEntity
                .status(resultCode.getCode())
                .body(Result.failure(
                        resultCode.getCode(),
                        e.getMessage()
                ));
    }

    /**
     * 处理请求参数校验异常
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<Void>> handleValidationException(
            MethodArgumentNotValidException e
    ) {
        String message = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("请求参数错误");

        return ResponseEntity
                .badRequest()
                .body(Result.failure(
                        ResultCode.BAD_REQUEST.getCode(),
                        message
                ));
    }

    /**
     * 处理单个参数校验异常
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Result<Void>> handleConstraintViolation(
            ConstraintViolationException e
    ) {
        return ResponseEntity
                .badRequest()
                .body(Result.failure(
                        ResultCode.BAD_REQUEST.getCode(),
                        e.getMessage()
                ));
    }

    /**
     * 处理其他未知异常
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleException(
            Exception e
    ) {
        log.error("系统发生未知异常", e);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Result.failure(
                        ResultCode.INTERNAL_ERROR
                ));
    }
}
