package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.ReceiveLogEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 接收日志表
 */
@Data
@Schema(description = "接收日志表")
public class ReceiveLogDTO extends ReceiveLogEntity {

}
