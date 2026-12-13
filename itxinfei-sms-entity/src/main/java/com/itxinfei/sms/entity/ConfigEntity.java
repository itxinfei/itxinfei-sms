package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 配置表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("config")
@Schema(description = "配置表")
public class ConfigEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "平台")
    private String platform;

    @Schema(description = "域名")
    private String domain;

    @Schema(description = "秘钥id")
    private String accessKeyId;

    @Schema(description = "秘钥值")
    private String accessKeySecret;

    @Schema(description = "其他配置 json格式")
    private String other;

    @Schema(description = "是否可用：0不可用")
    private Integer isActive;

    @Schema(description = "是否开启：0未开启")
    private Integer isEnable;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "级别")
    private Integer level;

    @Schema(description = "通道类型，1：文字，2：语音，3：推送")
    private Integer channelType;

}
