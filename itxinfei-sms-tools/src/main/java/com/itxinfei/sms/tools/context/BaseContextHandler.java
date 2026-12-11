package com.itxinfei.sms.tools.context;

/**
 * 当前登录用户上下文（线程内）。
 *
 * <p>由 {@code BaseContextFilter} 在请求入口写入，业务代码通过 getUserId 读取。</p>
 */
public final class BaseContextHandler {

    private static final ThreadLocal<Long> USER_ID = new ThreadLocal<>();
    private static final ThreadLocal<String> USER_NAME = new ThreadLocal<>();

    private BaseContextHandler() {
    }

    public static void setUserId(Long userId) {
        USER_ID.set(userId);
    }

    public static Long getUserId() {
        return USER_ID.get();
    }

    public static void setUserName(String userName) {
        USER_NAME.set(userName);
    }

    public static String getUserName() {
        return USER_NAME.get();
    }

    public static void clear() {
        USER_ID.remove();
        USER_NAME.remove();
    }
}