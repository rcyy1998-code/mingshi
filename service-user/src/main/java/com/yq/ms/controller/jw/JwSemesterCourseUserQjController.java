package com.yq.ms.controller.jw;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;
import com.yq.ms.entity.jw.JwSemesterCourseUserQj;
import com.yq.ms.service.jw.JwSemesterCourseUserQdService;
import com.yq.ms.service.jw.JwSemesterCourseUserQjService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-用户-请假记录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@RestController
@RequestMapping("/jw-semester-course-user-qj")
public class JwSemesterCourseUserQjController {

    @Resource
    JwSemesterCourseUserQjService jwSemesterCourseUserQjService;


    @PostMapping("qj")
    public ApiResult qj(@RequestBody JwSemesterCourseUserQj jwSemesterCourseUserQj){
        jwSemesterCourseUserQjService.qj(jwSemesterCourseUserQj);
        return  ApiResult.ok();
    }
}

