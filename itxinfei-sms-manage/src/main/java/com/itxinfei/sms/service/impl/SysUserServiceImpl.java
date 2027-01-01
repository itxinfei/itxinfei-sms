package com.itxinfei.sms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.itxinfei.sms.entity.SysUserEntity;
import com.itxinfei.sms.mapper.SysUserMapper;
import com.itxinfei.sms.service.SysUserService;
import com.itxinfei.sms.util.PasswordUtil;
import com.itxinfei.sms.util.SessionUtil;
import com.itxinfei.sms.vo.LoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 管理端账号服务实现。
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUserEntity> implements SysUserService {

    @Autowired
    private SessionUtil sessionUtil;

    @Override
    public LoginVO login(String loginName, String password) {
        if (!StringUtils.hasText(loginName) || !StringUtils.hasText(password)) {
            return null;
        }
        SysUserEntity user = getOne(new QueryWrapper<SysUserEntity>()
                .eq("username", loginName.trim())
                .last("limit 1"), false);
        if (user == null || !Integer.valueOf(1).equals(user.getStatus())) {
            return null;
        }
        if (!PasswordUtil.matches(password, user.getSalt(), user.getPassword())) {
            return null;
        }
        LoginVO vo = new LoginVO();
        vo.setToken(sessionUtil.createSession(user.getId()));
        vo.setUsername(user.getUsername());
        return vo;
    }
}
