package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 接收日志表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("receive_log")
@Schema(description = "接收日志")
public class ReceiveLogEntity extends BaseEntity {

    @Schema(description = "接入平台id")
    private String platformId;

    @Schema(description = "接入平台名称")
    private String platformName;

    @Schema(description = "业务信息 由平台方自定义")
    private String business;

    @Schema(description = "配置主键集合")
    private String configIds;

    @Schema(description = "模板")
    private String template;

    @Schema(description = "签名")
    private String signature;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "请求参数")
    private String request;

    @Schema(description = "错误信息")
    private String error;

    @Schema(description = "耗时")
    private Long useTime;

    @Schema(description = "日志id")
    private String apiLogId;

    @Schema(description = "状态：0失败，1成功")
    private int status;

    @Schema(description = "备注")
    private String remark;

}

