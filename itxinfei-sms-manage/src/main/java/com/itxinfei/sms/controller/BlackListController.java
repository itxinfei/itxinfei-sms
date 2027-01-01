package com.itxinfei.sms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itxinfei.sms.annotation.DefaultParams;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.tools.database.mybatis.conditions.Wraps;
import com.itxinfei.sms.tools.database.mybatis.conditions.query.LbqWrapper;
import com.itxinfei.sms.dto.BlackListDTO;
import com.itxinfei.sms.entity.BlackListEntity;
import com.itxinfei.sms.service.BlackListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

import static com.itxinfei.sms.tools.exception.code.ExceptionCode.BASE_VALID_PARAM;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;


/**
 * 黑名单
 *
 * @author itxinfei（心飞为你飞）
 *
 */
@RestController
@RequestMapping("blacklist")
@Tag(name = "黑名单")
public class BlackListController extends BaseController {
    @Autowired
    private BlackListService blackListService;

    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 根据条件分页查询黑名单
     * @param blackListDTO
     * @return
     */
    @GetMapping("page")
    @Operation(summary = "分页")
    public R<Page<BlackListEntity>> page(BlackListDTO blackListDTO) {
        Page<BlackListEntity> page = getPage();
        LbqWrapper<BlackListEntity> wrapper = Wraps.lbQ();
        //构建查询条件
        wrapper.like(BlackListEntity::getContent, blackListDTO.getContent())
                .like(BlackListEntity::getType, blackListDTO.getType())
                .orderByDesc(BlackListEntity::getCreateTime);
        //执行查询
        blackListService.page(page, wrapper);
        return R.success(page);
    }

    @GetMapping("{id}")
    @Operation(summary = "信息")
    public R<BlackListEntity> get(@PathVariable("id") String id) {
        BlackListEntity data = blackListService.getById(id);
        return R.success(data);
    }

    @PostMapping
    @Operation(summary = "保存")
    @DefaultParams
    public R save(@RequestBody BlackListEntity entity) {

        blackListService.save(entity);

        redisTemplate.delete("Black_" + 1);

        return R.success();
    }

    @PutMapping
    @Operation(summary = "修改")
    @DefaultParams
    public R update(@RequestBody BlackListEntity entity) {

        blackListService.updateById(entity);

        redisTemplate.delete("Black_" + 1);

        return R.success();
    }

    @DeleteMapping
    @Operation(summary = "删除")
    public R delete(@RequestBody List<String> ids) {

        blackListService.removeByIds(ids);

        redisTemplate.delete("Black_" + 1);

        return R.success();
    }

    @PostMapping("upload")
    @Operation(summary = "导入")
    public R<? extends Object> upload(@RequestParam(value = "file") MultipartFile file) {
        if (file.isEmpty()) {
            return fail(BASE_VALID_PARAM.build("导入内容为空"));
        }
        R<Boolean> res = blackListService.upload(file);
        redisTemplate.delete("Black_" + 1);
        return res;
    }

    @GetMapping("export")
    @Operation(summary = "导出")
    public void export(@RequestParam Map<String, Object> params, HttpServletResponse response) throws Exception {

    }
}
