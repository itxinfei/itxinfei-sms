package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 配置—签名表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("config_signature")
@Schema(description = "配置—签名表")
public class ConfigSignatureEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "配置主键")
    private String configId;

    @Schema(description = "签名主键")
    private String signatureId;

    @Schema(description = "通道签名")
    private String configSignatureCode;

    @Schema(description = "备注")
    private String remark;

}
