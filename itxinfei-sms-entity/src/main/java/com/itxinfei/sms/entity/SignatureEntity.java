package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 签名表
 */
@Data
@EqualsAndHashCode(callSuper=false)
@TableName("signature")
@Schema(description = "签名表")
public class SignatureEntity extends BaseEntity {
	private static final long serialVersionUID = 1L;

	@Schema(description = "签名名称")
	private String name;

	@Schema(description = "签名编码")
	private String code;

	@Schema(description = "签名内容")
	private String content;

	@Schema(description = "备注")
	private String remark;

}
