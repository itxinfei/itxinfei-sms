package com.itxinfei.sms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.entity.SendLogEntity;
import com.itxinfei.sms.service.ReceiveLogService;
import com.itxinfei.sms.service.SendLogService;
import com.itxinfei.sms.tools.utils.DateUtils;
import com.itxinfei.sms.vo.ReceiveLogVO;
import com.itxinfei.sms.vo.SendLogPageVO;
import com.itxinfei.sms.vo.SendLogVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;


/**
 * 日志表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@RestController
@RequestMapping("log")
@Tag(name = "日志")
public class LogController extends BaseController {
    @Autowired
    private SendLogService sendLogService;
    @Autowired
    private ReceiveLogService receiveLogService;

    @GetMapping("sendPage")
    @Operation(summary = "发送日志")
    public R<Page<SendLogVO>> sendPage(SendLogVO sendLogVO) {
        Page<SendLogVO> page = getPage();
        Map<String, Object> params = new HashMap<>();
        if (getStartCreateTime() != null)
            params.put("startCreateTime", DateUtils.format(getStartCreateTime(), DateUtils.DEFAULT_DATE_TIME_FORMAT));
        if (getEndCreateTime() != null)
            params.put("endCreateTime", DateUtils.format(getEndCreateTime(), DateUtils.DEFAULT_DATE_TIME_FORMAT));
        params.put("signatureName", sendLogVO.getSignatureName());
        params.put("templateName", sendLogVO.getTemplateName());
        params.put("mobile", sendLogVO.getMobile());
        params.put("platformName", sendLogVO.getPlatformName());
        Page<SendLogVO> sendLogVOPage = sendLogService.pageLog(page, params);
        return R.success(sendLogVOPage);
    }

    @GetMapping("receivePage")
    @Operation(summary = "接收日志")
    public R<Page<ReceiveLogVO>> receivePage(ReceiveLogVO receiveLogVO) {
        Page<ReceiveLogVO> page = getPage();
        Map<String, Object> params = new HashMap<>();
        if (getStartCreateTime() != null)
            params.put("startCreateTime", DateUtils.format(getStartCreateTime(), DateUtils.DEFAULT_DATE_TIME_FORMAT));
        if (getEndCreateTime() != null)
            params.put("endCreateTime", DateUtils.format(getEndCreateTime(), DateUtils.DEFAULT_DATE_TIME_FORMAT));
        params.put("platformName", receiveLogVO.getPlatformName());
        params.put("signatureName", receiveLogVO.getSignatureName());
        params.put("templateName", receiveLogVO.getTemplateName());
        Page<ReceiveLogVO> receiveLogVOPage = receiveLogService.pageLog(page, params);
        return R.success(receiveLogVOPage);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    public R<SendLogEntity> get(@PathVariable("id") Long id) {
        SendLogEntity data = sendLogService.getById(id);

        return R.success(data);
    }


    @GetMapping("sendLogPage")
    @Operation(summary = "发送记录")
    public R<Page<SendLogPageVO>> sendLogPage(SendLogPageVO sendLogPageVO) {
        Page<SendLogPageVO> page = getPage();
        Page<SendLogPageVO> sendLogVOPage = sendLogService.sendLogPage(page, sendLogPageVO);
        List<SendLogPageVO> record = sendLogVOPage.getRecords().stream().map(item -> {
            if (StringUtils.isNotBlank(item.getTemplateContent())) {
                String content = item.getTemplateContent().replaceAll("(\\$\\{)([\\w]+)(\\})", "******");
                item.setContentText(content);
                item.buildRemark();
                item.cleanBigField();
            }
            return item;
        }).collect(Collectors.toList());
        page.setRecords(record);
        return R.success(page);
    }

}
