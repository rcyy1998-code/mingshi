package com.yq.ms.controller.teacher;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;
import com.yq.ms.service.teacher.TeacherJwSpecialityBxService;
import com.yq.ms.service.teacher.TeacherJwSpecialityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 老师-大类专业-班型 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-jw-speciality-bx")
public class TeacherJwSpecialityBxController {


    @Resource
    TeacherJwSpecialityBxService teacherJwSpecialityBxService;

    @PostMapping("xzbx")
    public ApiResult xzbx(@RequestBody TeacherJwSpecialityBx teacherJwSpecialitybx){
        teacherJwSpecialityBxService.xzbx(teacherJwSpecialitybx);
        return  ApiResult.ok();
    }
    @PostMapping("xgbx")
    public ApiResult xgbx(@RequestBody TeacherJwSpecialityBx teacherJwSpecialitybx){
        teacherJwSpecialityBxService.xgbx(teacherJwSpecialitybx);
        return  ApiResult.ok();
    }
    @PostMapping("scbx")
    public ApiResult scbx(@RequestBody TeacherJwSpecialityBx teacherJwSpecialitybx){
        teacherJwSpecialityBxService.scbx(teacherJwSpecialitybx);
        return  ApiResult.ok();
    }
    @PostMapping("all")
    public ApiResult all(@RequestBody TeacherJwSpecialityBx teacherJwSpecialitybx){
        List<TeacherJwSpecialityBx> all = teacherJwSpecialityBxService.all(teacherJwSpecialitybx);
        return  ApiResult.ok().data(all);
    }
    @PostMapping("gjbxcxjs")
    public ApiResult gjbxcxjs(@RequestBody TeacherJwSpecialityBx teacherJwSpecialitybx){
        List<TeacherInformation> all = teacherJwSpecialityBxService.gjbxcxjs(teacherJwSpecialitybx);
        return  ApiResult.ok().data(all);
    }
}

