package com.itxinfei.sms.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.itxinfei.sms.entity.SysUserEntity;
import com.itxinfei.sms.vo.LoginVO;

/**
 * 管理端账号服务。
 */
public interface SysUserService extends IService<SysUserEntity> {

    /**
     * 校验登录名与口令，成功则创建会话并返回令牌；失败返回 null（不区分账号不存在与口令错误）。
     */
    LoginVO login(String loginName, String password);
}
