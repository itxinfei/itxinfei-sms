package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.ConfigEntity;

import java.util.List;

/**
 * 配置表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ConfigService extends IService<ConfigEntity> {

    List<ConfigEntity> findByTemplateSignature(String template, String signature);
}
