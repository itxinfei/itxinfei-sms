package com.itxinfei.sms.dto;

import com.itxinfei.sms.entity.ManualProcessEntity;
import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 人工处理任务表
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
@Schema(description = "人工处理任务表")
public class ManualProcessDTO extends ManualProcessEntity {

}
