package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 人工处理任务表
 */

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("manual_process")
@Schema(description = "人工处理任务表")
public class ManualProcessEntity extends BaseEntity {

    @Schema(description = "模板")
    private String template;

    @Schema(description = "签名")
    private String signature;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "请求参数")
    private String request;

    @Schema(description = "通道id集合")
    private String configIds;

    @Schema(description = "状态 0新建，1处理中，2处理成功，3处理失败")
    private int status;

    @Schema(description = "备注")
    private String remark;

}
