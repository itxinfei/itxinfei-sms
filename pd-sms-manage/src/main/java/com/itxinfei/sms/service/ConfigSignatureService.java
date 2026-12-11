package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.sms.dto.ConfigDTO;
import com.itxinfei.sms.entity.ConfigSignatureEntity;

/**
 * 配置—签名表
 */
public interface ConfigSignatureService extends IService<ConfigSignatureEntity> {

    void merge(ConfigDTO entity);
}
