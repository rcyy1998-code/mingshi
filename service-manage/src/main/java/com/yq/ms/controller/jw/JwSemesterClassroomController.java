package com.yq.ms.controller.jw;


import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwJwsj;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterClassroom;
import com.yq.ms.entity.jw.JwSemesterOrganization;
import com.yq.ms.service.jw.JwSemesterClassroomService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期信息-关联教室 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@RestController
@RequestMapping("/jw-semester-classroom")
public class JwSemesterClassroomController {

    @Resource
    JwSemesterClassroomService jwSemesterClassroomService;


    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemester jwSemester){
        jwSemesterClassroomService.add(jwSemester);
        return  ApiResult.ok();
    }

    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSemesterClassroom jwSemesterClassroom){
        jwSemesterClassroomService.delete(jwSemesterClassroom);
        return  ApiResult.ok();
    }

    @PostMapping("updateState")
    public ApiResult updateState(@RequestBody JwSemesterClassroom jwSemesterClassroom){
        jwSemesterClassroomService.updateState(jwSemesterClassroom);
        return  ApiResult.ok();
    }
}

