package com.itxinfei.sms.tools.exception.code;

/**
 * 异常码契约。枚举实现该接口后可携带参数拼装提示语。
 */
public interface BaseExceptionCode {

    int getCode();

    String getMsg();

    /**
     * 用参数依次替换 msg 中的 {} 占位符，返回新的异常码对象。
     */
    default BaseExceptionCode build(String... args) {
        final int code = getCode();
        String message = getMsg();
        if (args != null) {
            for (Object arg : args) {
                message = message.replaceFirst("\\{\\}", java.util.regex.Matcher.quoteReplacement(String.valueOf(arg)));
            }
        }
        final String msg = message;
        return new BaseExceptionCode() {
            @Override
            public int getCode() {
                return code;
            }

            @Override
            public String getMsg() {
                return msg;
            }

            @Override
            public String toString() {
                return msg;
            }
        };
    }
}