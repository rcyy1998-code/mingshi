package com.yq.ms.controller.teacher;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import com.yq.ms.service.teacher.TeacherJwSpecialityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 老师-大类专业 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-jw-speciality")
public class TeacherJwSpecialityController {

    @Resource
    TeacherJwSpecialityService teacherJwSpecialityService;


    @PostMapping("xzdlzy")
    public ApiResult xzdlzy(@RequestBody TeacherJwSpeciality teacherJwSpeciality){
        teacherJwSpecialityService.xzdlzy(teacherJwSpeciality);
        return  ApiResult.ok();
    }
    @PostMapping("xgdlzy")
    public ApiResult xgdlzy(@RequestBody TeacherJwSpeciality teacherJwSpeciality){
        teacherJwSpecialityService.xgdlzy(teacherJwSpeciality);
        return  ApiResult.ok();
    }


    @PostMapping("scdlzy")
    public ApiResult scdlzy(@RequestBody TeacherJwSpeciality teacherJwSpeciality){
        teacherJwSpecialityService.scdlzy(teacherJwSpeciality);
        return  ApiResult.ok();
    }
}

