package com.itxinfei.sms.config;

import com.itxinfei.sms.interceptor.AuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 管理端 Web 配置：登录态拦截器 + 可配置的跨域来源。
 *
 * <p>不再继承 tools 的 {@code BaseConfig}（其 {@code allowedOrigins("*")} 会对所有服务生效）。
 * 跨域来源由 {@code sms.cors.origins} 控制，多个用逗号分隔，默认 "*"
 * 仅用于本地开发；生产部署应配置为前端实际域名。</p>
 */
@Configuration
public class SmsManageWebConfiguration implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Value("${sms.cors.origins:*}")
    private String corsOrigins;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/user/login", "/doc.html", "/swagger-ui/**",
                        "/swagger-resources/**", "/webjars/**", "/v3/api-docs/**", "/favicon.ico");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(corsOrigins.split(","))
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                .allowedHeaders("*")
                .maxAge(3600);
    }
}
