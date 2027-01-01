package com.itxinfei.sms.job;

/**
 * 定时短信发送业务接口
 *
 * @author itxinfei（心飞为你飞）
 */
public interface SendTimingSms {
    void execute(String timing) throws InterruptedException;
}
