package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 配置—模板表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("config_template")
@Schema(description = "配置—模板表")
public class ConfigTemplateEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "配置主键")
    private String configId;

    @Schema(description = "模板主键")
    private String templateId;

    @Schema(description = "通道模板  可能为空")
    private String configTemplateCode;

    @Schema(description = "备注")
    private String remark;

}
