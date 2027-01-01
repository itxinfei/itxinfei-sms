package com.itxinfei.sms.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登录结果：会话令牌。
 *
 * <p>服务端不签发自包含 JWT，而是把 token 作为 Redis 会话键（sms:login:session:{token}），
 * 支持主动失效与过期，避免引入额外依赖。</p>
 */
@Data
@Schema(description = "登录结果")
public class LoginVO {

    @Schema(description = "会话令牌，后续请求放入请求头 Authorization 或 Cookie sessionToken")
    private String token;

    @Schema(description = "登录名")
    private String username;

}
