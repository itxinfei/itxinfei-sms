package com.itxinfei.sms.tools.common.handler;

import com.itxinfei.sms.tools.base.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.stream.Collectors;

/**
 * 全局异常处理基类，各服务的 ExceptionConfiguration 继承本类。
 */
@Slf4j
public class DefaultGlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public R<String> methodArgumentNotValid(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("；"));
        log.warn("参数校验失败: {}", message);
        return R.fail(R.VALID_EX_CODE, message.isEmpty() ? "参数校验失败" : message);
    }

    @ExceptionHandler(BindException.class)
    public R<String> bindException(BindException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("；"));
        log.warn("参数绑定失败: {}", message);
        return R.fail(R.VALID_EX_CODE, message.isEmpty() ? "参数绑定失败" : message);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public R<String> constraintViolation(ConstraintViolationException e) {
        String message = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining("；"));
        log.warn("参数校验失败: {}", message);
        return R.fail(R.VALID_EX_CODE, message.isEmpty() ? "参数校验失败" : message);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public R<String> missingParameter(MissingServletRequestParameterException e) {
        return R.fail(R.VALID_EX_CODE, "缺少必要参数：" + e.getParameterName());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public R<String> illegalArgument(IllegalArgumentException e) {
        log.warn("请求参数非法: {}", e.getMessage());
        return R.fail(R.VALID_EX_CODE, e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public R<String> exception(Exception e) {
        log.error("系统异常", e);
        String message = e.getMessage();
        return R.fail(message == null || message.trim().isEmpty() ? R.DEF_ERROR_MESSAGE : message);
    }
}