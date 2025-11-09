package com.yq.ms.controller.jw;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;
import com.yq.ms.service.jw.JwSemesterCourseUserQdService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-用户-签到记录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@RestController
@RequestMapping("/jw-semester-course-user-qd")
public class JwSemesterCourseUserQdController {

    @Resource
    JwSemesterCourseUserQdService jwSemesterCourseUserQdService;


    @PostMapping("qd")
    public ApiResult qd(@RequestBody JwSemesterCourseUserQd jwSemesterCourseUserQd){
        jwSemesterCourseUserQdService.qd(jwSemesterCourseUserQd);
        return  ApiResult.ok();
    }

    @PostMapping("ryjd")
    public ApiResult ryjd(@RequestBody JwSemesterCourseUserQd jwSemesterCourseUserQd){
        jwSemesterCourseUserQdService.ryjd(jwSemesterCourseUserQd);
        return  ApiResult.ok();
    }
}

