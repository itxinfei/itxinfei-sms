package com.itxinfei.sms.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.sms.entity.ReceiveLogEntity;
import com.itxinfei.sms.mapper.ReceiveLogMapper;
import com.itxinfei.sms.service.ReceiveLogService;
import org.springframework.stereotype.Service;

/**
 * 接收日志表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@Service
public class ReceiveLogServiceImpl extends ServiceImpl<ReceiveLogMapper, ReceiveLogEntity> implements ReceiveLogService {

}
