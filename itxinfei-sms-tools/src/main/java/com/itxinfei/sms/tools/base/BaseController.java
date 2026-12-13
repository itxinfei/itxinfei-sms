package com.itxinfei.sms.tools.base;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.tools.exception.code.BaseExceptionCode;
import com.itxinfei.sms.tools.utils.DateUtils;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

/**
 * 控制器基类：分页、时间范围、统一响应等公共能力。
 */
public abstract class BaseController {

    /** 默认页码 */
    private static final long DEFAULT_CURRENT = 1L;
    /** 默认每页条数 */
    private static final long DEFAULT_SIZE = 10L;

    private static HttpServletRequest currentRequest() {
        RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
        if (attributes instanceof ServletRequestAttributes) {
            return ((ServletRequestAttributes) attributes).getRequest();
        }
        return null;
    }

    protected String getParam(String name) {
        HttpServletRequest request = currentRequest();
        if (request == null) {
            return null;
        }
        String value = request.getParameter(name);
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }

    protected long getLongParam(String name, long defaultValue) {
        String value = getParam(name);
        if (value == null) {
            return defaultValue;
        }
        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /** 从请求参数 current / size 构建分页对象。 */
    protected <T> Page<T> getPage() {
        return new Page<>(getLongParam("current", DEFAULT_CURRENT), getLongParam("size", DEFAULT_SIZE));
    }

    protected <T> Page<T> getPage(long current, long size) {
        return new Page<>(current, size);
    }

    /** 请求参数 startCreateTime。 */
    protected LocalDateTime getStartCreateTime() {
        return DateUtils.parseAsLocalDateTime(getParam("startCreateTime"));
    }

    /** 请求参数 endCreateTime。 */
    protected LocalDateTime getEndCreateTime() {
        return DateUtils.parseAsLocalDateTime(getParam("endCreateTime"));
    }

    protected R<Boolean> success() {
        return R.success();
    }

    protected <E> R<E> success(E data) {
        return R.success(data);
    }

    protected <E> R<E> success(E data, String msg) {
        return R.success(data, msg);
    }

    protected <E> R<E> fail(String msg) {
        return R.fail(msg);
    }

    protected <E> R<E> fail(int code, String msg) {
        return R.fail(code, msg);
    }

    protected <E> R<E> fail(BaseExceptionCode exceptionCode) {
        if (exceptionCode == null) {
            return R.fail(R.DEF_ERROR_MESSAGE);
        }
        return R.fail(exceptionCode.getCode(), exceptionCode.getMsg());
    }
}