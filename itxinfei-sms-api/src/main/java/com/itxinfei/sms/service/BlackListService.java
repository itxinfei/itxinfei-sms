package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.BlackListEntity;

import java.util.List;

/**
 * 黑名单
 *
 * @author itxinfei（心飞为你飞）
 *
 */
public interface BlackListService extends IService<BlackListEntity> {

    List<String> listByType(String s);
}
