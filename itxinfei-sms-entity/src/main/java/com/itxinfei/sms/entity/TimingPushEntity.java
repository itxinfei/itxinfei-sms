package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 定时发送
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("timing_push")
@Schema(description = "定时发送")
public class TimingPushEntity extends BaseEntity {

    @Schema(description = "模板")
    private String template;

    @Schema(description = "签名")
    private String signature;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "参数json")
    private String request;

    @Schema(description = "状态 0:未处理 1:已处理")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "发送时间")
    private String timing;

}

