package com.itxinfei.sms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.annotation.DefaultParams;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.tools.database.mybatis.conditions.Wraps;
import com.itxinfei.sms.tools.database.mybatis.conditions.query.LbqWrapper;
import com.itxinfei.sms.dto.ConfigDTO;
import com.itxinfei.sms.dto.ConfigUpdateOtherDTO;
import com.itxinfei.sms.dto.SignatureDTO;
import com.itxinfei.sms.dto.TemplateDTO;
import com.itxinfei.sms.entity.ConfigEntity;
import com.itxinfei.sms.entity.ConfigSignatureEntity;
import com.itxinfei.sms.entity.ConfigTemplateEntity;
import com.itxinfei.sms.entity.base.BaseEntity;
import com.itxinfei.sms.service.*;
import com.itxinfei.sms.util.SecretMaskUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;


/**
 * 配置表
 * @author itxinfei（心飞为你飞）
 *
 */
@RestController
@RequestMapping("config")
@Tag(name = "通道配置")
public class ConfigController extends BaseController {

    @Autowired
    private ConfigService configService;
    @Autowired
    private ConfigSignatureService configSignatureService;
    @Autowired
    private SignatureService signatureService;
    @Autowired
    private ConfigTemplateService configTemplateService;
    @Autowired
    private TemplateService templateService;


    /**
     * [查询] 分页查询
     *
     * @return
     *
     */
    @GetMapping("page")
    @Operation(summary = "分页")
    public R<Page<ConfigEntity>> page(ConfigDTO configDTO) {
        Page<ConfigEntity> page = getPage();
        LbqWrapper<ConfigEntity> wrapper = Wraps.lbQ();

        //构建分页查询条件
        wrapper.like(ConfigEntity::getName, configDTO.getName())
                .like(ConfigEntity::getAccessKeyId, configDTO.getAccessKeyId())
                .like(ConfigEntity::getAccessKeySecret, configDTO.getAccessKeySecret())
                .eq(ConfigEntity::getChannelType, configDTO.getChannelType())
                .eq(ConfigEntity::getPlatform, configDTO.getPlatform())
                .eq(ConfigEntity::getDomain, configDTO.getDomain())
                .eq(ConfigEntity::getIsActive, configDTO.getIsActive())
                .eq(ConfigEntity::getIsEnable, configDTO.getIsEnable())
                .orderByAsc(ConfigEntity::getLevel);

        configService.page(page, wrapper);
        // 密钥不回显：统一替换为固定掩码，避免随列表接口外泄
        page.getRecords().forEach(item -> item.setAccessKeySecret(SecretMaskUtil.mask(item.getAccessKeySecret())));
        return success(page);
    }

    /**
     * 根据id查询通道信息
     */
    @GetMapping("{id}")
    @Operation(summary = "信息")
    public R<ConfigDTO> get(@PathVariable("id") String id) {

        ConfigEntity data = configService.getById(id);
        if (null == data || StringUtils.isEmpty(data.getId())) {
            return R.fail("Id Not Found");
        }
        ConfigDTO configDTO = new ConfigDTO();
        BeanUtils.copyProperties(data, configDTO);
        // 密钥不回显：统一替换为固定掩码，避免随详情接口外泄
        configDTO.setAccessKeySecret(SecretMaskUtil.mask(configDTO.getAccessKeySecret()));

        Map params = new HashMap();
        params.put("configId", id);
        List<SignatureDTO> signatureDtos = signatureService.customList(params);
        //configDTO.setSignatureDTOS(signatureDtos);
        configDTO.setSignatureIds(signatureDtos.stream().map(item -> item.getId()).collect(Collectors.toList()));

        List<TemplateDTO> templateDtos = templateService.customList(params);
        //configDTO.setTemplateDTOS(templateDtos);
        configDTO.setTemplateIds(templateDtos.stream().map(item -> item.getId()).collect(Collectors.toList()));

        return R.success(configDTO);
    }

    @PostMapping
    @Operation(summary = "保存")
    @DefaultParams
    public R save(@RequestBody ConfigDTO entity) {
        if (configService.getByName(entity.getName()) != null) {
            return R.fail("通道名称重复");
        }

        //获取通道优先级
        configService.getNewLevel(entity);

        //保存通道信息
        configService.save(entity);

        //通知短信发送服务、更新通道优先级
        configService.sendUpdateMessage();

        return R.success();
    }

    @PostMapping("level")
    @Operation(summary = "排序")
    public R level(@RequestBody List<String> ids) {
        for (int i = 0; i < ids.size(); i++) {
            LambdaUpdateWrapper<ConfigEntity> updateWrapper = new LambdaUpdateWrapper();
            updateWrapper.eq(BaseEntity::getId, ids.get(i));
            updateWrapper.eq(ConfigEntity::getIsEnable, 1);
            updateWrapper.set(ConfigEntity::getLevel, (i + 1));
            configService.update(updateWrapper);
        }
        configService.sendUpdateMessage();
        return R.success();
    }


    @PutMapping
    @Operation(summary = "修改")
    @DefaultParams
    public R update(@RequestBody ConfigDTO entity) {
        ConfigEntity config = configService.getByName(entity.getName());
        if (config != null && !config.getId().equals(entity.getId())) {
            return R.fail("通道名称重复");
        }

        // 密钥不回显：提交值若为掩码或空，回填库中原值，避免掩码被写库
        if (SecretMaskUtil.maskedOrBlank(entity.getAccessKeySecret())) {
            ConfigEntity origin = configService.getById(entity.getId());
            entity.setAccessKeySecret(origin == null ? null : origin.getAccessKeySecret());
        }

        //根据id修改配置信息
        configService.updateById(entity);

        //更新通道和签名关系
        configSignatureService.merge(entity);

        //更新通道和短信模板关系
        configTemplateService.merge(entity);

        //通知短信发送服务修改通道优先级
        configService.sendUpdateMessage();

        return R.success();
    }

    @PutMapping("other")
    @Operation(summary = "关联内修改")
    public R updateOther(@RequestBody ConfigUpdateOtherDTO dto) {
        if (org.apache.commons.lang3.StringUtils.isNotBlank(dto.getSignatureId())) {
            LambdaUpdateWrapper<ConfigSignatureEntity> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(ConfigSignatureEntity::getConfigId, dto.getConfigId());
            wrapper.eq(ConfigSignatureEntity::getSignatureId, dto.getSignatureId());
            wrapper.set(ConfigSignatureEntity::getConfigSignatureCode, dto.getConfigSignatureCode());
            configSignatureService.update(wrapper);
        }
        if (org.apache.commons.lang3.StringUtils.isNotBlank(dto.getTemplateId())) {
            LambdaUpdateWrapper<ConfigTemplateEntity> wrapper = new LambdaUpdateWrapper<>();
            wrapper.eq(ConfigTemplateEntity::getConfigId, dto.getConfigId());
            wrapper.eq(ConfigTemplateEntity::getTemplateId, dto.getTemplateId());
            wrapper.set(ConfigTemplateEntity::getConfigTemplateCode, dto.getConfigTemplateCode());
            configTemplateService.update(wrapper);
        }
        return R.success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    public R delete(@RequestBody List<String> ids) {
        configService.removeByIds(ids);

        ids.forEach(item -> {
            LambdaQueryWrapper<ConfigSignatureEntity> signatureWrapper = new LambdaQueryWrapper<>();
            signatureWrapper.eq(ConfigSignatureEntity::getConfigId, item);
            configSignatureService.remove(signatureWrapper);

            LambdaQueryWrapper<ConfigTemplateEntity> templateWrapper = new LambdaQueryWrapper<>();
            templateWrapper.eq(ConfigTemplateEntity::getConfigId, item);
            configTemplateService.remove(templateWrapper);
        });

        configService.sendUpdateMessage();
        return R.success();
    }

}
