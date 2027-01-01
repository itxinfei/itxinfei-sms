package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.ConfigEntity;
import lombok.Data;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 配置表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@Data
@Schema(description = "配置表")
public class ConfigDTO extends ConfigEntity {

    private int lastSuccessNumInAnHour;

    private int lastSuccessNum;

    @Schema(description = "签名信息")
    private List<SignatureDTO> signatureDTOS;
    @Schema(description = "签名id集合")
    private List<String> signatureIds;

    @Schema(description = "模板信息")
    private List<TemplateDTO> templateDTOS;
    @Schema(description = "模板id集合")
    private List<String> templateIds;

    @Schema(description = "测试")
    private PlatformDTO platformDTO;
}
