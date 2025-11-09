package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSemesterCourseKctk;
import com.yq.ms.service.jw.JwSemesterCourseKctkService;
import com.yq.ms.vo.JwSemesterCourseKctkVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程-课程退课 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@RestController
@RequestMapping("/jw-semester-course-kctk")
public class JwSemesterCourseKctkController {

    @Resource
    JwSemesterCourseKctkService jwSemesterCourseKctkService;

    @PostMapping("kctk")
    public ApiResult kctk(@RequestBody JwSemesterCourse jwSemesterCourse){
        jwSemesterCourseKctkService.kctk(jwSemesterCourse);
        return  ApiResult.ok();
    }

    @PostMapping("page")
    public ApiResult page(@RequestBody JwSemesterCourseKctkVo vo){
        IPage<JwSemesterCourseKctk> page = jwSemesterCourseKctkService.page(vo);
        return  ApiResult.ok().data(page);
    }
}

