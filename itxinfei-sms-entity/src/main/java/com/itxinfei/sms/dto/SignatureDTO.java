package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.SignatureEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 签名表
 */
@Data
@Schema(description = "签名表")
public class SignatureDTO extends SignatureEntity {

    @Schema(description = "是否选中")
    private boolean selected;

    @Schema(description = "三方通道签名")
    private String configSignatureCode;

    @Schema(description = "通道id")
    private String configId;
}
