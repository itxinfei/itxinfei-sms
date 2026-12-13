package com.itxinfei.sms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.sms.dto.ConfigDTO;
import com.itxinfei.sms.entity.ConfigSignatureEntity;
import com.itxinfei.sms.mapper.ConfigSignatureMapper;
import com.itxinfei.sms.service.ConfigSignatureService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 配置—签名表
 */
@Service
public class ConfigSignatureServiceImpl extends ServiceImpl<ConfigSignatureMapper, ConfigSignatureEntity> implements ConfigSignatureService {

    private static final Logger LOG = LoggerFactory.getLogger(ConfigSignatureServiceImpl.class);

    @Override
    public void merge(ConfigDTO entity) {
        if (!CollectionUtils.isEmpty(entity.getSignatureIds())) {
            LambdaQueryWrapper<ConfigSignatureEntity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ConfigSignatureEntity::getConfigId, entity.getId());

            // 数据库中的关联项
            List<ConfigSignatureEntity> dbList = this.list(wrapper);
            List<String> dbSignatureIds = dbList.stream().map(item -> item.getSignatureId()).collect(Collectors.toList());
            // 删除
            List<String> deleteIds = dbSignatureIds.stream().filter(item -> !entity.getSignatureIds().contains(item)).collect(Collectors.toList());
            // 新增
            List<String> addIds = entity.getSignatureIds().stream().filter(item -> !dbSignatureIds.contains(item)).collect(Collectors.toList());


            if (!CollectionUtils.isEmpty(deleteIds)) {
                wrapper.in(ConfigSignatureEntity::getSignatureId, deleteIds);
                this.remove(wrapper);
        LOG.info("删除成功 config:{} deleteIds:{}", entity.getId(), deleteIds);
            }
            if (!CollectionUtils.isEmpty(addIds)) {
                List<ConfigSignatureEntity> configSignatureEntities = addIds.stream().map(item -> {
                    ConfigSignatureEntity configSignatureEntity = new ConfigSignatureEntity();
                    configSignatureEntity.setConfigId(entity.getId());
                    configSignatureEntity.setSignatureId(item);
                    return configSignatureEntity;
                }).collect(Collectors.toList());
                this.saveBatch(configSignatureEntities);
        LOG.info("新增成功 config:{} addIds:{}", entity.getId(), addIds);
            }
        }
    }
}
