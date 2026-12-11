package com.itxinfei.test;

import com.itxinfei.sms.SmsServerApplication;
import com.itxinfei.sms.entity.ConfigEntity;
import com.itxinfei.sms.service.ConfigService;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = SmsServerApplication.class)
public class Test {
    //@Autowired
    private ConfigService configService;

    //@org.junit.Test
    public void test1(){
        List<ConfigEntity> configEntities = configService.listForConnect();
        System.out.println(configEntities);
    }

    //@org.junit.Test
    public void test2(){
        List<ConfigEntity> configEntities = configService.listForNewConnect();
        System.out.println(configEntities);
    }
}
