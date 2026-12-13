package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.TimingPushEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 定时发送
 */
@Data
@Schema(description = "定时发送")
public class TimingPushDTO extends TimingPushEntity {

}
