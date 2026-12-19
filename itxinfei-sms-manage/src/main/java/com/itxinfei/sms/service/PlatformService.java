package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.PlatformEntity;

/**
 * 接入平台
 *
 * @author itxinfei
 *
 */
public interface PlatformService extends IService<PlatformEntity> {

    PlatformEntity getByName(String name);
}
