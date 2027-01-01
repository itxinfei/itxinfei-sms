package com.itxinfei.sms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登录请求。
 */
@Data
@Schema(description = "登录请求")
public class LoginDTO {

    @Schema(description = "登录名（用户名或手机号）")
    private String loginName;

    @Schema(description = "明文口令")
    private String password;

}
