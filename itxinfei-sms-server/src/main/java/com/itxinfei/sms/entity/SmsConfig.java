/**
 * Copyright (c) 2019 联智合创 All rights reserved.
 * <p>
 * http://www.witlinked.com
 * <p>
 * 版权所有，侵权必究！
 *
 * Copyright (c) 2026 itxinfei（心飞为你飞）
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.itxinfei.sms.entity;
import lombok.Data;

import java.io.Serializable;
import java.util.LinkedHashMap;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 短信配置信息
 *
 * @author itxinfei（心飞为你飞）
 */
@Data
@Schema(description = "短信配置信息")
public class SmsConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String domain;
    private String name;

    @Schema(description = "平台 ali：阿里云  mengwang：梦网")
    private String platform;

    @Schema(description = "AccessKeyId")
    private String accessKeyId;

    @Schema(description = "AccessKeySecret")
    private String accessKeySecret;

    private LinkedHashMap<String, String> otherConfig = new LinkedHashMap<>();

    public String get(String key) {
        return otherConfig.get(key);
    }

    public void set(String key, String value) {
        this.otherConfig.put(key, value);
    }

}
