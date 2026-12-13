package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.SendLogEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;


/**
 * 日志表
 */
@Data
@Schema(description = "日志表")
public class SendLogDTO extends SendLogEntity {

}
