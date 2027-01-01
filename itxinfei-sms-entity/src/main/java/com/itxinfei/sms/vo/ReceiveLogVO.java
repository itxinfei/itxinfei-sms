package com.itxinfei.sms.vo;

import com.itxinfei.sms.entity.ReceiveLogEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author itxinfei（心飞为你飞）
 */
@Data
@Schema(description = "接收日志表")
public class ReceiveLogVO extends ReceiveLogEntity {

    @Schema(description = "通道名称")
    private String configName;
    @Schema(description = "签名名称")
    private String signatureName;
    @Schema(description = "模板名称")
    private String templateName;
}
