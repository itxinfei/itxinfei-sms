package com.itxinfei.sms.controller;

import com.itxinfei.sms.dto.LoginDTO;
import com.itxinfei.sms.service.SysUserService;
import com.itxinfei.sms.tools.base.BaseController;
import com.itxinfei.sms.util.SessionHolder;
import com.itxinfei.sms.util.SessionUtil;
import com.itxinfei.sms.vo.LoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端账号：登录 / 登出。
 *
 * <p>登录前唯一的匿名接口；其余管理端接口统一由 AuthInterceptor 校验会话。</p>
 */
@RestController
@RequestMapping("user")
@Tag(name = "账号")
public class UserController extends BaseController {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SessionUtil sessionUtil;

    @Operation(summary = "登录")
    @PostMapping("login")
    public Object login(@RequestBody LoginDTO loginDTO) {
        LoginVO vo = sysUserService.login(loginDTO.getLoginName(), loginDTO.getPassword());
        if (vo == null) {
            return fail("用户名或口令错误");
        }
        return success(vo);
    }

    @Operation(summary = "登出")
    @PostMapping("logout")
    public Object logout(HttpServletRequest request) {
        sessionUtil.removeSession(SessionHolder.resolveToken(request));
        return success();
    }
}
