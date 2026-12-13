package com.itxinfei.sms.tools.database.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Repository;

/**
 * MyBatis-Plus 基础装配：Mapper 扫描 + 分页插件。
 *
 * <p>替代原 pd-tools-databases 中的 BaseDatabaseConfiguration / BaseMybatisConfiguration。
 * 单数据源场景直接复用 mybatis-plus-spring-boot4-starter 与 druid-spring-boot-4-starter 的自动装配。</p>
 */
@Configuration
@MapperScan(basePackages = "com.itxinfei.sms", annotationClass = Repository.class)
public class MybatisPlusConfiguration {

    @Bean
    public MybatisPlusInterceptor paginationInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        PaginationInnerInterceptor pagination = new PaginationInnerInterceptor(DbType.MYSQL);
        pagination.setMaxLimit(-1L);
        interceptor.addInnerInterceptor(pagination);
        return interceptor;
    }
}