package com.itxinfei.sms.dto;
import lombok.Data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Schema(description = "短信批量发送参数")
public class SmsBatchParamsDTO extends BaseParamsDTO {
    @Schema(description = "手机号集合")
    private List<String> mobile = new ArrayList<>();
    @Schema(description = "模板编码集合")
    private List<String> template = new ArrayList<>();
    @Schema(description = "签名编码集合")
    private List<String> signature = new ArrayList<>();
    @Schema(description = "参数集合")
    private List<LinkedHashMap<String, String>> params = new ArrayList<>();
    @Schema(description = "批次编码")
    private String batchCode;

}
