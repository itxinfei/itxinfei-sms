package com.itxinfei.sms.sms.service;

import com.itxinfei.sms.sms.dto.R;
import com.itxinfei.sms.sms.dto.SmsBatchParamsDTO;
import com.itxinfei.sms.sms.dto.SmsParamsDTO;

public interface SmsSendService {
    R sendSms(SmsParamsDTO smsParamsDTO);

    R batchSendSms(SmsBatchParamsDTO smsBatchParamsDTO);
}
