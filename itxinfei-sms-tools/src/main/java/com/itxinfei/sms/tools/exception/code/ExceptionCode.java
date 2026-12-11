package com.itxinfei.sms.tools.exception.code;

/**
 * 业务异常码字典。
 */
public enum ExceptionCode implements BaseExceptionCode {

    // 系统类
    SUCCESS(0, "ok"),
    FAIL(-1, "系统繁忙，请稍候再试"),
    TIMEOUT(-2, "请求超时，请稍候再试"),
    BASE_VALID_PARAM(-9, "参数验证失败"),
    OPERATION_EX_CODE(-10, "业务处理失败"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "请求资源不存在"),

    // 业务类
    SMS_PLATFORM_NOT_EXIST(10001, "短信平台不存在"),
    SMS_CONFIG_NOT_EXIST(10002, "通道配置不存在"),
    SMS_TEMPLATE_NOT_EXIST(10003, "短信模板不存在"),
    SMS_SIGNATURE_NOT_EXIST(10004, "短信签名不存在"),
    SMS_SEND_FAIL(10005, "短信发送失败：{}"),
    SMS_BLACK_LIST(10006, "手机号在黑名单中：{}");

    private final int code;
    private final String msg;

    ExceptionCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }
}