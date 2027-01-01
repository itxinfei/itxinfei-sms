package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.ReceiveLogEntity;
import com.itxinfei.sms.vo.ReceiveLogVO;
import com.itxinfei.sms.vo.StatisticsCountVO;

import java.util.List;
import java.util.Map;

/**
 * 接收日志表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
public interface ReceiveLogService extends IService<ReceiveLogEntity> {

    Page<ReceiveLogVO> pageLog(Page<ReceiveLogVO> page, Map<String, Object> params);

    List<StatisticsCountVO> top10(Map params);

    List<StatisticsCountVO> trend(Map params);
}
