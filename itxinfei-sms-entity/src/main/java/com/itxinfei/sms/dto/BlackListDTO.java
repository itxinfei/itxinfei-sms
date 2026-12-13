package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.BlackListEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 黑名单
 */
@Data
@Schema(description = "黑名单")
public class BlackListDTO extends BlackListEntity {

}
