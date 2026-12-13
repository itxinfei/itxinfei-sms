package com.itxinfei.sms.tools.base;

import com.alibaba.fastjson2.JSONObject;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 统一响应体。
 *
 * <p>心飞短信自研实现，替代原 pd-tools-core 中的 R。code=0 表示成功。</p>
 *
 * @param <T> 业务数据类型
 */
@Getter
@Setter
@Accessors(chain = true)
@SuppressWarnings({"AlibabaClassNamingShouldBeCamel"})
public class R<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String DEF_ERROR_MESSAGE = "系统繁忙，请稍候再试";
    public static final String HYSTRIX_ERROR_MESSAGE = "请求超时，请稍候再试";

    public static final int SUCCESS_CODE = 0;
    public static final int FAIL_CODE = -1;
    public static final int TIMEOUT_CODE = -2;
    /** 统一参数验证异常 */
    public static final int VALID_EX_CODE = -9;
    /** 业务操作异常 */
    public static final int OPERATION_EX_CODE = -10;

    private int code;
    private T data;
    private String msg = "ok";
    private String path;
    private Map<String, Object> extra;
    private long timestamp = System.currentTimeMillis();

    private R() {
    }

    public R(int code, T data, String msg) {
        this.code = code;
        this.data = data;
        this.msg = msg;
    }

    public static <E> R<E> result(int code, E data, String msg) {
        return new R<>(code, data, msg);
    }

    public static <E> R<E> success(E data) {
        return new R<>(SUCCESS_CODE, data, "ok");
    }

    public static R<Boolean> success() {
        return new R<>(SUCCESS_CODE, true, "ok");
    }

    public static <E> R<E> success(E data, String msg) {
        return new R<>(SUCCESS_CODE, data, msg);
    }

    public static <E> R<E> fail(int code, String msg) {
        return new R<>(code, null, (msg == null || msg.isEmpty()) ? DEF_ERROR_MESSAGE : msg);
    }

    public static <E> R<E> fail(String msg) {
        return fail(OPERATION_EX_CODE, msg);
    }

    public static <E> R<E> fail(String msg, Object... args) {
        String message = (msg == null || msg.isEmpty()) ? DEF_ERROR_MESSAGE : msg;
        return new R<>(OPERATION_EX_CODE, null, String.format(message, args));
    }

    /**
     * 追加附加数据，返回自身便于链式调用。
     */
    public R<T> put(String key, Object value) {
        if (this.extra == null) {
            this.extra = new HashMap<>(8);
        }
        this.extra.put(key, value);
        return this;
    }

    public Boolean getIsSuccess() {
        return this.code == SUCCESS_CODE || this.code == 200;
    }

    public Boolean getIsError() {
        return !getIsSuccess();
    }

    @Override
    public String toString() {
        return JSONObject.toJSONString(this);
    }
}