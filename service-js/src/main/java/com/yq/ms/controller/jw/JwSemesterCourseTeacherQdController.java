package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.service.jw.JwSemesterCourseTeacherQdService;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-教师-签到记录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@RestController
@RequestMapping("/jw-semester-course-teacher-qd")
public class JwSemesterCourseTeacherQdController {

    @Resource
    JwSemesterCourseTeacherQdService jwSemesterCourseTeacherQdService;

    @PostMapping("qd")
    public ApiResult qd(@RequestBody JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd){
        jwSemesterCourseTeacherQdService.qd(jwSemesterCourseTeacherQd);
        return  ApiResult.ok();
    }
}

