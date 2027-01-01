package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.dto.ConfigDTO;
import com.itxinfei.sms.entity.ConfigTemplateEntity;

/**
 * 配置—模板表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ConfigTemplateService extends IService<ConfigTemplateEntity> {

    void merge(ConfigDTO entity);
}
