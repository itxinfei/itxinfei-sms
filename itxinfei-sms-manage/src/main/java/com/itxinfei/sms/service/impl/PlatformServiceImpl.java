package com.itxinfei.sms.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.sms.entity.PlatformEntity;
import com.itxinfei.sms.mapper.PlatformMapper;
import com.itxinfei.sms.service.PlatformService;
import org.springframework.stereotype.Service;

/**
 * 接入平台
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@Service
public class PlatformServiceImpl extends ServiceImpl<PlatformMapper, PlatformEntity> implements PlatformService {

    @Override
    public PlatformEntity getByName(String name) {
        LambdaUpdateWrapper<PlatformEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(PlatformEntity::getName, name);
        return this.getOne(wrapper);
    }
}
