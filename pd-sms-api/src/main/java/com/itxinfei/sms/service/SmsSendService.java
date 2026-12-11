package com.itxinfei.sms.service;

import com.itxinfei.sms.dto.SmsBatchParamsDTO;
import com.itxinfei.sms.dto.SmsParamsDTO;

public interface SmsSendService {
    void send(SmsParamsDTO smsParamsDTO);

    void batchSend(SmsBatchParamsDTO smsBatchParamsDTO);
}
