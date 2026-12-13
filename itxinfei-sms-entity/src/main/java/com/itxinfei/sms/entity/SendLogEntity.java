package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import com.itxinfei.sms.exception.SmsException;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 日志表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("send_log")
@Schema(description = "发送日志")
public class SendLogEntity extends BaseEntity {

    @Schema(description = "配置主键")
    private String configId;

    @Schema(description = "配置平台")
    private String configPlatform;

    @Schema(description = "配置名称")
    private String configName;

    @Schema(description = "模板")
    private String template;

    @Schema(description = "签名")
    private String signature;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "请求参数")
    private String request;

    @Schema(description = "返回参数")
    private String response;

    @Schema(description = "错误信息")
    private String error;

    @Schema(description = "耗时")
    private Long useTime;

    @Schema(description = "状态：0失败，1成功")
    private Integer status;

    @Schema(description = "日志id")
    private String apiLogId;

    @Schema(description = "备注")
    private String remark;

//    public void buildRemark() {
//		this.remark = error;
//    }

    public void checkResponse(String response) {
        if (response.startsWith("FAIL@#@")) {
            String[] responseArray = response.split("@#@");
            this.response = responseArray[2];
            throw new SmsException(responseArray[1]);
        } else {
            this.response = response;
        }
    }
}
