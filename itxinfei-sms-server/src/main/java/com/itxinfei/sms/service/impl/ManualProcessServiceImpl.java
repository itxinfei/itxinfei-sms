package com.itxinfei.sms.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.sms.entity.ManualProcessEntity;
import com.itxinfei.sms.mapper.ManualProcessMapper;
import com.itxinfei.sms.service.ManualProcessService;
import org.springframework.stereotype.Service;

/**
 * 人工处理任务表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@Service
public class ManualProcessServiceImpl extends ServiceImpl<ManualProcessMapper, ManualProcessEntity> implements ManualProcessService {

}
