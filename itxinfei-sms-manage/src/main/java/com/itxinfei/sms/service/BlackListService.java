package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.sms.tools.base.R;
import com.itxinfei.sms.entity.BlackListEntity;
import org.springframework.web.multipart.MultipartFile;

/**
 * 黑名单
 *
 * @author 传智播客
 *
 */
public interface BlackListService extends IService<BlackListEntity> {

    R<Boolean> upload(MultipartFile file);
}
