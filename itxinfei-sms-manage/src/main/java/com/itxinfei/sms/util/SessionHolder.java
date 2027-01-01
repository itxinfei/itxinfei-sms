package com.itxinfei.sms.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.util.StringUtils;

/**
 * 从请求中解析会话令牌：优先请求头 Authorization（支持 Bearer 前缀），其次 Cookie sessionToken。
 */
public final class SessionHolder {

    public static final String AUTH_HEADER = "Authorization";
    public static final String TOKEN_COOKIE = "sessionToken";
    public static final String BEARER_PREFIX = "Bearer ";

    private SessionHolder() {
    }

    public static String resolveToken(HttpServletRequest request) {
        String header = request.getHeader(AUTH_HEADER);
        if (StringUtils.hasText(header)) {
            header = header.trim();
            return header.startsWith(BEARER_PREFIX) ? header.substring(BEARER_PREFIX.length()).trim() : header;
        }
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (TOKEN_COOKIE.equals(cookie.getName()) && StringUtils.hasText(cookie.getValue())) {
                    return cookie.getValue().trim();
                }
            }
        }
        return null;
    }
}
