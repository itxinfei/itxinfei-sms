package com.itxinfei.sms.tools.config;

import com.itxinfei.sms.tools.web.BaseContextFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

/**
 * 登录上下文过滤器装配。
 */
@Configuration
public class LoginContextConfiguration {

    @Bean
    public FilterRegistrationBean<BaseContextFilter> baseContextFilterRegistration() {
        FilterRegistrationBean<BaseContextFilter> registration = new FilterRegistrationBean<>(new BaseContextFilter());
        registration.addUrlPatterns("/*");
        registration.setName("baseContextFilter");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 10);
        return registration;
    }
}