package com.itxinfei.sms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.itxinfei.sms.entity.base.BaseEntity;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 黑名单
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = false)
@TableName("black_list")
@Schema(description = "黑名单")
public class BlackListEntity extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "类型：1短信、2邮件、3微信")
    private String type;
    @Schema(description = "内容：手机号")
    private String content;
    @Schema(description = "备注")
    private String remark;

}
