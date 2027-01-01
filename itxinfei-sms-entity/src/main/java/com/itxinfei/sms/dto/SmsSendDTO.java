package com.itxinfei.sms.dto;
import lombok.Data;

import java.util.List;
import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author itxinfei（心飞为你飞）
 */
@Data
@Schema(description = "短信发送")
public class SmsSendDTO {
    @Schema(description = "手机号")
    private String mobile;
    @Schema(description = "模板编码")
    private String template;
    @Schema(description = "签名编码")
    private String signature;
    @Schema(description = "参数")
    private Map<String, String> params;
    @Schema(description = "通道配置编码")
    private List<String> configIds;
    @Schema(description = "定时时间 yyyy-MM-dd HH:mm")
    private String sendTime;
    @Schema(description = "日志主键")
    private String logId;
    @Schema(description = "批次编码")
    private String batchCode;
}
