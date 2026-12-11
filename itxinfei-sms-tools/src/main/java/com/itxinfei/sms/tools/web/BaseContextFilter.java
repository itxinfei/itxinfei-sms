package com.itxinfei.sms.tools.web;

import com.itxinfei.sms.tools.context.BaseContextHandler;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * 请求入口写入当前用户上下文，请求结束清理 ThreadLocal。
 *
 * <p>用户身份取请求头 X-User-Id（兼容网关透传），没有则不写入。</p>
 */
public class BaseContextFilter implements Filter {

    public static final String USER_ID_HEADER = "X-User-Id";
    public static final String USER_NAME_HEADER = "X-User-Name";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        try {
            if (request instanceof HttpServletRequest) {
                HttpServletRequest httpRequest = (HttpServletRequest) request;
                String userId = httpRequest.getHeader(USER_ID_HEADER);
                if (userId != null && !userId.trim().isEmpty()) {
                    try {
                        BaseContextHandler.setUserId(Long.valueOf(userId.trim()));
                    } catch (NumberFormatException ignored) {
                        // 非法用户标识直接忽略
                    }
                }
                String userName = httpRequest.getHeader(USER_NAME_HEADER);
                if (userName != null && !userName.trim().isEmpty()) {
                    BaseContextHandler.setUserName(userName);
                }
            }
            chain.doFilter(request, response);
        } finally {
            BaseContextHandler.clear();
        }
    }
}