package com.itxinfei.test;

import com.itxinfei.sms.SmsApiApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;
@SpringBootTest(classes = SmsApiApplication.class)
public class RedisListTest {
private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RedisListTest.class);
    @Autowired
    private RedisTemplate redisTemplate;

    //生产消息
    @Test
    public void testPush(){
        for (int i = 0; i < 100; i++) {
            redisTemplate.opsForList().leftPush("mylist","msg" + i);
        }
    }

    //消费消息
    //@Test
    public void testPop(){
        while (true){
            Object mylist = redisTemplate.opsForList().rightPop("mylist",5l, TimeUnit.SECONDS);
            if(mylist != null){
                log.info("消费消息：{}", mylist);
            }
        }
    }
}
