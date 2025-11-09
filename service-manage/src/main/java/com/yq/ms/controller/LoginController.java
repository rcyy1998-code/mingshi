package com.yq.ms.controller;

import com.yq.ms.service.permission.UserService;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.permission.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@Slf4j
@RestController
public class LoginController {
    @Resource
    private UserService userService;

    @PostMapping("login")
    public ApiResult login(@RequestBody User user){
        log.info("登录>>"+user.getUsername());
        Map<String, Object> userinfo = userService.login(user);
        return ApiResult.ok().data(userinfo);
    }


    @PostMapping("getToken")
    public ApiResult getToken(@RequestBody User user){
        Map<String, Object> userinfo = userService.getToken(user);
        return ApiResult.ok().data(userinfo);
    }

    /**
     * 切换身份
     */
    @PostMapping("cut")
    public ApiResult cut() {
        Map<String, Object> cut = userService.cut();
        return ApiResult.ok().data(cut);
    }

}