package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 接入平台
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("platform")
@Schema(description = "接入平台")
public class PlatformEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "名称")
    private String name;

    @Schema(description = "认证 key")
    private String accessKeyId;

    @Schema(description = "认证 秘钥")
    private String accessKeySecret;

    @Schema(description = "ip地址")
    private String ipAddr;

    @Schema(description = "是否需要鉴权 0 不需要")
    private Integer needAuth;

    @Schema(description = "是否可用：0不可用")
    private Integer isActive;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "等级")
    private Integer level;

}
