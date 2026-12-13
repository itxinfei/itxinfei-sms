package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.TemplateEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 模板表
 */
@Data
@Schema(description = "模板表")
public class TemplateDTO extends TemplateEntity {

    @Schema(description = "是否选中")
    private boolean selected;

    @Schema(description = "通道模板  可能为空")
    private String configTemplateCode;

    @Schema(description = "通道id")
    private String configId;
}
