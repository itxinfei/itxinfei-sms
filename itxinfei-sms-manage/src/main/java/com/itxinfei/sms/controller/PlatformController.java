package com.itxinfei.sms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.annotation.DefaultParams;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.tools.database.mybatis.conditions.Wraps;
import com.itxinfei.sms.tools.database.mybatis.conditions.query.LbqWrapper;
import com.itxinfei.sms.dto.PlatformDTO;
import com.itxinfei.sms.entity.PlatformEntity;
import com.itxinfei.sms.service.PlatformService;
import com.itxinfei.sms.util.SecretMaskUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;


/**
 * 配置表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@RestController
@RequestMapping("platform")
@Tag(name = "接入平台")
public class PlatformController extends BaseController {

    @Autowired
    private PlatformService platformService;

    /**
     * [查询] 分页查询
     *
     * @return
     * @author itxinfei（心飞为你飞）
     *
     */
    @GetMapping("page")
    @Operation(summary = "分页")
    public R<Page<PlatformEntity>> page(PlatformDTO platformDTO) {
        Page<PlatformEntity> page = getPage();
        LbqWrapper<PlatformEntity> wrapper = Wraps.lbQ();

        wrapper.like(StringUtils.isNotEmpty(platformDTO.getAccessKeyId()), PlatformEntity::getAccessKeyId, platformDTO.getAccessKeyId())
                .like(StringUtils.isNotEmpty(platformDTO.getAccessKeySecret()), PlatformEntity::getAccessKeySecret, platformDTO.getAccessKeySecret())
                .like(StringUtils.isNotEmpty(platformDTO.getIpAddr()), PlatformEntity::getIpAddr, platformDTO.getIpAddr())
                .like(StringUtils.isNotEmpty(platformDTO.getName()), PlatformEntity::getName, platformDTO.getName())
                .eq(platformDTO.getNeedAuth() != null, PlatformEntity::getNeedAuth, platformDTO.getNeedAuth())
                .eq(platformDTO.getIsActive() != null, PlatformEntity::getIsActive, platformDTO.getIsActive())
                .orderByDesc(PlatformEntity::getIsActive, PlatformEntity::getCreateTime);

        platformService.page(page, wrapper);
        // 密钥不回显：统一替换为固定掩码，避免随列表接口外泄
        page.getRecords().forEach(item -> item.setAccessKeySecret(SecretMaskUtil.mask(item.getAccessKeySecret())));
        return success(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    public R<PlatformEntity> get(@PathVariable("id") String id) {
        PlatformEntity data = platformService.getById(id);
        if (data != null) {
            data.setAccessKeySecret(SecretMaskUtil.mask(data.getAccessKeySecret()));
        }

        return R.success(data);
    }

    @PostMapping
    @Operation(summary = "保存")
    @DefaultParams
    public R save(@RequestBody PlatformEntity entity) {
        if (StringUtils.isBlank(entity.getAccessKeyId())) {
            entity.setAccessKeyId(UUID.randomUUID().toString().replace("-", ""));
        }
        if (StringUtils.isBlank(entity.getAccessKeySecret())) {
            entity.setAccessKeySecret(UUID.randomUUID().toString().replace("-", ""));
        }
        if (platformService.getByName(entity.getName()) != null) {
            return R.fail("应用名称重复");
        }
        platformService.save(entity);

        return R.success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @DefaultParams
    public R update(@RequestBody PlatformEntity entity) {
        PlatformEntity platform = platformService.getByName(entity.getName());
        if (platform != null && !platform.getId().equals(entity.getId())) {
            return R.fail("应用名称重复");
        }

        // 密钥不回显：提交值若为掩码或空，回填库中原值，避免掩码被写库
        if (SecretMaskUtil.maskedOrBlank(entity.getAccessKeySecret())) {
            PlatformEntity origin = platformService.getById(entity.getId());
            entity.setAccessKeySecret(origin == null ? null : origin.getAccessKeySecret());
        }

        platformService.updateById(entity);

        return R.success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    public R delete(@RequestBody List<String> ids) {

        platformService.removeByIds(ids);

        return R.success();
    }

}
