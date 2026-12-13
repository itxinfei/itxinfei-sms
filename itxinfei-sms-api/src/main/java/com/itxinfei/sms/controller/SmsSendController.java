package com.itxinfei.sms.controller;

import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.dto.SmsBatchParamsDTO;
import com.itxinfei.sms.dto.SmsParamsDTO;
import com.itxinfei.sms.exception.SmsException;
import com.itxinfei.sms.service.SmsSendService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * 短信发送接口
 * header 中存放鉴权信息、平台信息
 * body 中只有短信内容
 */
@RestController
@RequestMapping("sms")
@Tag(name = "短信发送接口")
@Slf4j
public class SmsSendController {

    @Autowired
    private SmsSendService smsSendService;

    @PostMapping("send")
    @Operation(summary = "发送短信")
    public R send(@RequestBody SmsParamsDTO smsParamsDTO) {
        log.info("发送短信 params:{}", smsParamsDTO);
        try {
            smsSendService.send(smsParamsDTO);
        } catch (SmsException e) {
            log.error("发送异常", e);
            return R.fail(e.getMessage());
        }
        return R.success();
    }

    @PostMapping("batchSend")
    @Operation(summary = "批量发送短信(手机号、签名、模板、参数 一一对应)")
    public R batchSend(@RequestBody SmsBatchParamsDTO smsBatchParamsDTO) {
        log.info("批量发送短信 params:{}", smsBatchParamsDTO);
        try {
            smsSendService.batchSend(smsBatchParamsDTO);
        } catch (SmsException e) {
            return R.fail(e.getMessage());
        }
        return R.success();
    }
}
