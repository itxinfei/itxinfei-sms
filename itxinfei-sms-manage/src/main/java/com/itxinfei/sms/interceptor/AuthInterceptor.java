package com.itxinfei.sms.interceptor;

import com.itxinfei.sms.util.SessionHolder;
import com.itxinfei.sms.util.SessionUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

/**
 * 管理端登录态拦截器。
 *
 * <p>除登录接口与文档静态资源外，所有请求必须携带有效会话（Authorization 头或 sessionToken Cookie）。
 * 会话存于 Redis，校验通过顺延有效期。</p>
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    /** 免登录路径（支持 Ant 风格） */
    private static final String[] WHITELIST = {
            "/user/login",
            "/doc.html",
            "/swagger-ui/**",
            "/swagger-resources/**",
            "/webjars/**",
            "/v3/api-docs/**",
            "/favicon.ico"
    };

    @Autowired
    private SessionUtil sessionUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        if (contextPath != null && !contextPath.isEmpty() && uri.startsWith(contextPath)) {
            uri = uri.substring(contextPath.length());
        }
        for (String pattern : WHITELIST) {
            if (uri.matches(pattern.replace("**", ".*"))) {
                return true;
            }
        }

        String token = SessionHolder.resolveToken(request);
        String userId = token == null ? null : sessionUtil.validateAndRefresh(token);
        if (userId == null) {
            writeUnauthorized(response);
            return false;
        }
        request.setAttribute("currentUserId", userId);
        return true;
    }

    private void writeUnauthorized(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401,\"msg\":\"未登录或登录已过期\",\"data\":null}");
    }
}
