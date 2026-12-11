package com.itxinfei.sms.config.datasource;


import com.itxinfei.pinda.database.datasource.BaseMybatisConfiguration;
import com.itxinfei.pinda.database.properties.DatabaseProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

/**
 * 配置一些拦截器
 */
@Configuration
@Slf4j
public class SmsServerMybatisAutoConfiguration extends BaseMybatisConfiguration {


    public SmsServerMybatisAutoConfiguration(DatabaseProperties databaseProperties) {
        super(databaseProperties);

    }

}
