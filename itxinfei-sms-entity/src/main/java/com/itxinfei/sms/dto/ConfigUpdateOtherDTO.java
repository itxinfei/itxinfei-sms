package com.itxinfei.sms.dto;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 配置表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@Data
@Schema(description = "通道修改关联中的其他配置")
public class ConfigUpdateOtherDTO {

    @Schema(description = "签名id")
    private String signatureId;
    @Schema(description = "三方通道签名")
    private String configSignatureCode;

    @Schema(description = "模板id")
    private String templateId;
    @Schema(description = "三方通道模板")
    private String configTemplateCode;

    @Schema(description = "通道id")
    private String configId;
}
