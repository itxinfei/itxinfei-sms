package com.itxinfei.sms.vo;

import com.itxinfei.sms.entity.SendLogEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 日志表
 */
@Data
@Schema(description = "发送日志")
public class SendLogVO extends SendLogEntity {
    @Schema(description = "签名名称")
    private String signatureName;
    @Schema(description = "模板名称")
    private String templateName;

    @Schema(description = "接入平台id")
    private String platformId;
    @Schema(description = "接入平台名称")
    private String platformName;
}
