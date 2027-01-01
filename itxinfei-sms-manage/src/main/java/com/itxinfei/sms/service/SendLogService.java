package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.SendLogEntity;
import com.itxinfei.sms.vo.MarketingStatisticsCountVO;
import com.itxinfei.sms.vo.SendLogPageVO;
import com.itxinfei.sms.vo.SendLogVO;
import com.itxinfei.sms.vo.StatisticsCountVO;

import java.util.List;
import java.util.Map;

/**
 * 日志表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
public interface SendLogService extends IService<SendLogEntity> {

    Page<SendLogVO> pageLog(Page<SendLogVO> page, Map<String, Object> params);

    List<StatisticsCountVO> trend(Map params);

    Page<StatisticsCountVO> countPage(Page<StatisticsCountVO> page, Map<String, Object> params);

    List<Map> countForConfig(Map params);

    List<Map> rateForConfig(Map params);

    MarketingStatisticsCountVO getMarketingCountByBusinessId(String id);

    Page<SendLogPageVO> sendLogPage(Page<SendLogPageVO> page, SendLogPageVO sendLogPageVO);
}
