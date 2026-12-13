package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.PlatformEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 配置表
 */
@Data
@Schema(description = "接入平台")
public class PlatformDTO extends PlatformEntity {

}
