package com.yq.ms.controller;

import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.user.UserService;
import com.yq.ms.utils.wechat.model.MiniAppLoginModel;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
public class LoginController {

    @Resource
    UserService userService;
    /**
     * 小程序登陆
     *
     */
    @PostMapping("/login")
    public ApiResult miniAppLogin(@RequestBody MiniAppLoginModel vo) {
        System.out.println("开始时间："+System.currentTimeMillis());
        Map<String, Object> map = userService.wechatLogin(vo);
        System.out.println("结束时间："+System.currentTimeMillis());
        return ApiResult.ok().data(map);
    }
    @PostMapping("/userInfo")
    public ApiResult userInfo() {
        return ApiResult.ok().data(userService.userInfo());
    }
    /**
     * 更新用户
     */
    @PostMapping("user/update")
    public ApiResult updateState(@RequestBody MiniAppLoginModel model) {
        model.setId(UserThreadLocal.get().getId());
        userService.update(model);
        return ApiResult.ok();
    }
    /**
     * 是否可以切换身份
     */
    @PostMapping("isCut")
    public ApiResult isCut() {
        Map<String, Object> cut = userService.isCut();
        return ApiResult.ok().data(cut);
    }
    /**
     * 切换身份
     */
    @PostMapping("cut")
    public ApiResult cut() {
        Map<String, Object> cut = userService.cut();
        return ApiResult.ok().data(cut);
    }

    /**
     * 切换身份
     */
    @PostMapping("kqhdsf")
    public ApiResult kqhdsf() {
        List<Map<String, Object>> kqhdsf = userService.kqhdsf();
        return ApiResult.ok().data(kqhdsf);
    }
}
