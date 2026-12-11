package com.itxinfei.sms.tools.user.annotation;

import com.itxinfei.sms.tools.config.LoginContextConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 开启登录用户上下文解析（写入 BaseContextHandler）。
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(LoginContextConfiguration.class)
public @interface EnableLoginArgResolver {
}