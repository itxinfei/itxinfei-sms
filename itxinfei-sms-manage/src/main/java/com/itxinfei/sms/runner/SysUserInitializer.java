package com.itxinfei.sms.runner;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.itxinfei.sms.entity.SysUserEntity;
import com.itxinfei.sms.mapper.SysUserMapper;
import com.itxinfei.sms.util.PasswordUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 首次启动初始化：sys_user 为空时创建 admin 账号。
 *
 * <p>口令取值优先级：配置 sms.auth.admin-init-password &gt; 随机生成并只在启动日志打印一次。
 * 生产部署请显式配置该值，或在登录后通过数据库工具重置哈希。</p>
 */
@Component
@Order(10)
public class SysUserInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(SysUserInitializer.class);

    @Autowired
    private SysUserMapper sysUserMapper;

    @Value("${sms.auth.admin-init-password:}")
    private String initPassword;

    @Override
    public void run(String... args) {
        Long count = sysUserMapper.selectCount(new QueryWrapper<SysUserEntity>());
        if (count != null && count > 0) {
            return;
        }
        boolean generated = !StringUtils.hasText(initPassword);
        String rawPassword = generated
                ? UUID.randomUUID().toString().replace("-", "").substring(0, 12)
                : initPassword;

        SysUserEntity user = new SysUserEntity();
        user.setId(UUID.randomUUID().toString().replace("-", ""));
        user.setUsername("admin");
        user.setSalt(PasswordUtil.randomSalt());
        user.setPassword(PasswordUtil.hash(rawPassword, user.getSalt()));
        user.setStatus(1);
        user.setCreateTime(LocalDateTime.now());
        sysUserMapper.insert(user);

        if (generated) {
            log.warn("sys_user 表为空，已自动创建管理员账号：admin，初始口令：{}（仅本次启动打印，请立即修改）", rawPassword);
        } else {
            log.info("sys_user 表为空，已按配置的管理员初始口令创建账号：admin");
        }
    }
}
