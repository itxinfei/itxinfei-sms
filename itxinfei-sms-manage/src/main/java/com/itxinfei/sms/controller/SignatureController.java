package com.itxinfei.sms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.annotation.DefaultParams;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.tools.database.mybatis.conditions.Wraps;
import com.itxinfei.sms.tools.database.mybatis.conditions.query.LbqWrapper;
import com.itxinfei.sms.dto.SignatureDTO;
import com.itxinfei.sms.entity.ReceiveLogEntity;
import com.itxinfei.sms.entity.SignatureEntity;
import com.itxinfei.sms.service.ReceiveLogService;
import com.itxinfei.sms.service.SignatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;


/**
 * 签名表
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@RestController
@RequestMapping("signature")
@Tag(name = "签名表")
public class SignatureController extends BaseController {
    @Autowired
    private SignatureService signatureService;
    @Autowired
    private ReceiveLogService receiveLogService;

    @GetMapping("page")
    @Operation(summary = "分页")
    public R<Page<SignatureEntity>> page(SignatureDTO signatureDTO) {
        Page<SignatureEntity> page = getPage();
        LbqWrapper<SignatureEntity> wrapper = Wraps.lbQ();

        wrapper.like(SignatureEntity::getName, signatureDTO.getName())
                .like(SignatureEntity::getCode, signatureDTO.getCode())
                .like(SignatureEntity::getContent, signatureDTO.getContent())
                .orderByDesc(SignatureEntity::getCreateTime);

        signatureService.page(page, wrapper);
        return R.success(page);
    }

    @GetMapping("customPage")
    @Operation(summary = "自定义分页")
    public R<Page<SignatureDTO>> customPage(SignatureDTO signatureDTO) {
        Page<SignatureDTO> page = getPage();

        Map params = new HashMap();
        params.put("name", signatureDTO.getName());
        params.put("code", signatureDTO.getCode());
        params.put("configId", signatureDTO.getConfigId());

        signatureService.customPage(page, params);
        return R.success(page);
    }

    @GetMapping("list")
    @Operation(summary = "全部")
    public R<List<SignatureEntity>> list(SignatureDTO signatureDTO) {
        LbqWrapper<SignatureEntity> wrapper = Wraps.lbQ();

        wrapper.like(SignatureEntity::getName, signatureDTO.getName())
                .like(SignatureEntity::getCode, signatureDTO.getCode())
                .like(SignatureEntity::getContent, signatureDTO.getContent())
                .orderByDesc(SignatureEntity::getCreateTime);

        List<SignatureEntity> list = signatureService.list(wrapper);
        return R.success(list);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    public R<SignatureEntity> get(@PathVariable("id") String id) {
        SignatureEntity data = signatureService.getById(id);

        return R.success(data);
    }

    @PostMapping
    @Operation(summary = "保存")
    @DefaultParams
    public R save(@RequestBody SignatureEntity entity) {
        String code = signatureService.getNextCode();
        entity.setCode(code);
        entity.setContent(entity.getName());
        if (signatureService.getByName(entity.getName()) != null) {
            return R.fail("模板名称重复");
        }
        signatureService.save(entity);
        return R.success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @DefaultParams
    public R update(@RequestBody SignatureEntity entity) {
        SignatureEntity signature = signatureService.getByName(entity.getName());
        if (signature != null && !signature.getId().equals(entity.getId())) {
            return R.fail("模板名称重复");
        }
        signatureService.updateById(entity);

        return R.success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    public R delete(@RequestBody List<String> ids) {

        List<String> codes = new ArrayList<>();
        List<String> nids = new ArrayList<>();

        for (String id : ids) {
            SignatureEntity signature = signatureService.getById(id);
            if (signature == null) {
                continue;
            }

            LambdaQueryWrapper<ReceiveLogEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ReceiveLogEntity::getSignature, signature.getCode());
            List<ReceiveLogEntity> logs = receiveLogService.list(wrapper);
            if (logs.size() > 0) {
                // 已使用过无法删除
                codes.add(signature.getCode());
            } else {
                nids.add(id);
            }
        }

        if (nids.size() > 0) {
            signatureService.removeByIds(nids);
        }

        return R.success(codes);
    }
}
