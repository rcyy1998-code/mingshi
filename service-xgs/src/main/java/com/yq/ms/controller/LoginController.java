package com.yq.ms.controller;

import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.user.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
public class LoginController {

    @Resource
    UserService userService;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @PostMapping("/userInfo")
    public ApiResult userInfo() {
        return ApiResult.ok().data(userService.userInfo());
    }
    /**
     * 切换身份
     */
    @PostMapping("kqhdsf")
    public ApiResult kqhdsf() {
        List<Map<String, Object>> kqhdsf = userService.kqhdsf();
        return ApiResult.ok().data(kqhdsf);
    }

    @PostMapping("xgdlsj")
    public ApiResult xgdlsj() {
         teacherInformationMapper.xgdlsj(UserThreadLocal.get().getTeacherId(),new Date());
        return ApiResult.ok();
    }
}
