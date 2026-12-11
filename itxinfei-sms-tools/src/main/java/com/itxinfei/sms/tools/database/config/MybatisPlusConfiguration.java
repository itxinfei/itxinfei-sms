package com.itxinfei.sms.tools.database.config;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Repository;

/**
 * MyBatis-Plus 基础装配：Mapper 扫描 + 分页插件。
 *
 * <p>替代原 pd-tools-databases 中的 BaseDatabaseConfiguration / BaseMybatisConfiguration。
 * 单数据源场景直接复用 mybatis-plus-boot-starter 与 druid-spring-boot-starter 的自动装配。</p>
 */
@Configuration
@MapperScan(basePackages = "com.itxinfei.sms", annotationClass = Repository.class)
public class MybatisPlusConfiguration {

    @Bean
    public PaginationInterceptor paginationInterceptor() {
        PaginationInterceptor paginationInterceptor = new PaginationInterceptor();
        paginationInterceptor.setLimit(-1);
        return paginationInterceptor;
    }
}