package com.itxinfei.sms.dto;
import lombok.Data;

import java.util.Map;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Schema(description = "短信发送参数")
public class SmsParamsDTO extends BaseParamsDTO {
    @Schema(description = "手机号")
    private String mobile;
    @Schema(description = "模板编码")
    private String template;
    @Schema(description = "签名编码")
    private String signature;
    @Schema(description = "参数")
    private Map<String, String> params;

}
