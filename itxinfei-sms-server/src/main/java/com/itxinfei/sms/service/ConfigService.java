package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.ConfigEntity;

import java.util.Collection;
import java.util.List;

/**
 * 配置表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ConfigService extends IService<ConfigEntity> {

    /**
     * 通道配置信息列表
     * @return
     */
    List<ConfigEntity> listForConnect();

    List<ConfigEntity> listForNewConnect();

    boolean updateBatchById(Collection<ConfigEntity> entityList);
}
