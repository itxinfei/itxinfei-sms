package com.itxinfei.sms.dto;
import lombok.Data;

import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
public class BaseParamsDTO implements Serializable {
    @Schema(description = "接入key")
    private String accessKeyId;
    @Schema(description = "认证值")
    private String encryption;
    @Schema(description = "发送时间戳")
    private String timestamp;
    @Schema(description = "定时时间 yyyy-MM-dd HH:mm")
    private String sendTime;
}
