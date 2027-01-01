package com.itxinfei.sms.controller;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.annotation.DefaultParams;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.tools.database.mybatis.conditions.Wraps;
import com.itxinfei.sms.tools.database.mybatis.conditions.query.LbqWrapper;
import com.itxinfei.sms.dto.TemplateDTO;
import com.itxinfei.sms.entity.ReceiveLogEntity;
import com.itxinfei.sms.entity.TemplateEntity;
import com.itxinfei.sms.service.ReceiveLogService;
import com.itxinfei.sms.service.TemplateService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;


/**
 * 模板表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@RestController
@RequestMapping("template")
@Tag(name = "模板表")
public class TemplateController extends BaseController {
    @Autowired
    private TemplateService templateService;
    @Autowired
    private ReceiveLogService receiveLogService;

    @GetMapping("page")
    @Operation(summary = "分页")
    public R<Page<TemplateEntity>> page(TemplateDTO templateDTO) {
        Page<TemplateEntity> page = getPage();
        LbqWrapper<TemplateEntity> wrapper = Wraps.lbQ();

        wrapper.like(TemplateEntity::getName, templateDTO.getName())
                .like(TemplateEntity::getCode, templateDTO.getCode())
                .like(TemplateEntity::getContent, templateDTO.getContent())
                .orderByDesc(TemplateEntity::getCreateTime);

        templateService.page(page, wrapper);
        return R.success(page);
    }

    @GetMapping("customPage")
    @Operation(summary = "自定义分页")
    public R<Page<TemplateDTO>> customPage(TemplateDTO templateDTO) {
        Page<TemplateDTO> page = getPage();

        Map params = new HashMap();
        params.put("name", templateDTO.getName());
        params.put("code", templateDTO.getCode());
        params.put("configId", templateDTO.getConfigId());

        templateService.customPage(page, params);
        return R.success(page);
    }

    @GetMapping("list")
    @Operation(summary = "全部")
    public R<List<TemplateEntity>> list(TemplateDTO templateDTO) {
        LbqWrapper<TemplateEntity> wrapper = Wraps.lbQ();

        wrapper.like(TemplateEntity::getName, templateDTO.getName())
                .like(TemplateEntity::getCode, templateDTO.getCode())
                .like(TemplateEntity::getContent, templateDTO.getContent())
                .orderByDesc(TemplateEntity::getCreateTime);

        List<TemplateEntity> list = templateService.list(wrapper);
        return R.success(list);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    public R<TemplateEntity> get(@PathVariable("id") String id) {
        TemplateEntity data = templateService.getById(id);

        return R.success(data);
    }

    @GetMapping("paramFields")
    @Operation(summary = "获取参数信息")
    public R paramFields(@RequestParam String code) {
        TemplateEntity template = templateService.getByCode(code);
        char[] charArray = template.getContent().toCharArray();
        boolean flag = false;
        List<String> fields = new ArrayList<>();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '{' && i >= 1 && charArray[i - 1] == '$') {
                flag = true;
                continue;
            }
            if (charArray[i] == '}' && flag) {
                fields.add(stringBuffer.toString());
                stringBuffer.setLength(0);
                flag = false;
                continue;
            }
            if (flag) {
                stringBuffer.append(charArray[i]);
            }
        }
        Map result = new HashMap();
        result.put("data", fields);
        result.put("content", template.getContent());
        return R.success(result);
    }

    @PostMapping
    @Operation(summary = "保存")
    @DefaultParams
    public R save(@RequestBody TemplateEntity entity) {
        String code = templateService.getNextCode();
        entity.setCode(code);
        if (templateService.getByName(entity.getName()) != null) {
            return R.fail("模板名称重复");
        }
        templateService.save(entity);

        return R.success();
    }

    @PostMapping("build")
    @Operation(summary = "构建模板内容")
    @DefaultParams
    public R<String> build(@RequestBody TemplateEntity entity) {
        JSONObject jsonObject = new JSONObject();
        if (StringUtils.isNotBlank(entity.getContent()) && entity.getContent().startsWith("[")) {
            JSONArray jsonArray = JSON.parseArray(entity.getContent());
            for (int i = 0; i < jsonArray.size(); i++) {
                jsonObject.putAll(jsonArray.getJSONObject(i));
            }
        }
        TemplateEntity templateEntity = templateService.getByCode(entity.getCode());
        if (templateEntity == null || CollectionUtils.isEmpty(jsonObject) || StringUtils.isBlank(templateEntity.getContent())) {
            return R.fail("参数异常");
        }
        String content = templateEntity.getContent();
        for (String key : jsonObject.keySet()) {
            content = content.replaceAll("\\$\\{" + key + "}", jsonObject.getString(key));
        }
        return R.success(content);
    }

    @PutMapping
    @Operation(summary = "修改")
    @DefaultParams
    public R update(@RequestBody TemplateEntity entity) {

        TemplateEntity template = templateService.getByName(entity.getName());
        if (template != null && !template.getId().equals(entity.getId())) {
            return R.fail("模板名称重复");
        }
        templateService.updateById(entity);

        return R.success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    public R delete(@RequestBody List<String> ids) {

        List<String> codes = new ArrayList<>();
        List<String> nids = new ArrayList<>();

        for (String id : ids) {
            TemplateEntity template = templateService.getById(id);
            if (template == null) {
                continue;
            }

            LambdaQueryWrapper<ReceiveLogEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ReceiveLogEntity::getTemplate, template.getCode());
            List<ReceiveLogEntity> logs = receiveLogService.list(wrapper);
            if (logs.size() > 0) {
                // 已使用过无法删除
                codes.add(template.getCode());
            } else {
                nids.add(id);
            }
        }

        if (nids.size() > 0) {
            templateService.removeByIds(nids);
        }

        return R.success(codes);
    }
}
