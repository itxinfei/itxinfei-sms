package com.itxinfei.sms.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.sms.entity.TimingPushEntity;
import com.itxinfei.sms.mapper.TimingPushMapper;
import com.itxinfei.sms.service.TimingPushService;
import org.springframework.stereotype.Service;

/**
 * 定时发送
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@Service
public class TimingPushServiceImpl extends ServiceImpl<TimingPushMapper, TimingPushEntity> implements TimingPushService {

}
