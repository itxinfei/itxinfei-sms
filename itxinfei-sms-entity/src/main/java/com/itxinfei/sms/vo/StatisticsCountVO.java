package com.itxinfei.sms.vo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @author itxinfei（心飞为你飞）
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "数量统计")
public class StatisticsCountVO {

    @Schema(description = "总数")
    private int count;
    @Schema(description = "成功数")
    private int success;
    @Schema(description = "失败数")
    private int fail;
    @Schema(description = "时间")
    private String date;
    @Schema(description = "成功率")
    private String successRate;
}
