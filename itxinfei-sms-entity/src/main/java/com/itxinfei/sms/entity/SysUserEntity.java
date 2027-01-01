package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 管理端账号（用于登录鉴权）。
 *
 * <p>password 存储 SHA-256(salt + ':' + 明文) 的十六进制串，salt 每账号随机，
 * 库里不保留任何可反推的明文字段。</p>
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sys_user")
@Schema(description = "管理端账号")
public class SysUserEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "登录名（用户名或手机号）")
    private String username;

    @Schema(description = "加盐哈希后的口令")
    private String password;

    @Schema(description = "口令盐值")
    private String salt;

    @Schema(description = "状态：1启用，0停用")
    private Integer status;

}
