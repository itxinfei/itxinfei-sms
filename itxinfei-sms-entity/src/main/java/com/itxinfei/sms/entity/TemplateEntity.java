package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 模板表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("template")
@Schema(description = "模板表")
public class TemplateEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "模板名称")
    private String name;

    @Schema(description = "模板编码")
    private String code;

    @Schema(description = "模板内容")
    private String content;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "模板类型 1:验证码 2:通知 3:推广")
    private int type;

}
