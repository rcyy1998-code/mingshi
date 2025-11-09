package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseKctk;
import com.yq.ms.entity.jw.JwSemesterCourseKctkXq;
import com.yq.ms.service.jw.JwSemesterCourseKctkXqService;
import com.yq.ms.vo.JwSemesterCourseKctkVo;
import com.yq.ms.vo.JwSemesterCourseKctkXqVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-课程退课_详情 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@RestController
@RequestMapping("/jw-semester-course-kctk-xq")
public class JwSemesterCourseKctkXqController {

    @Resource
    JwSemesterCourseKctkXqService jwSemesterCourseKctkXqService;

    @PostMapping("page")
    public ApiResult page(@RequestBody JwSemesterCourseKctkXqVo vo){
        IPage<JwSemesterCourseKctkXq> page = jwSemesterCourseKctkXqService.page(vo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("get")
    public ApiResult get(@RequestBody JwSemesterCourseKctkXq jwSemesterCourseKctkXq){
        JwSemesterCourseKctkXq jwSemesterCourseKctkXq1 = jwSemesterCourseKctkXqService.get(jwSemesterCourseKctkXq);
        return  ApiResult.ok().data(jwSemesterCourseKctkXq1);
    }
    @PostMapping("updateFylx")
    public ApiResult updateFylx(@RequestBody JwSemesterCourseKctkXq jwSemesterCourseKctkXq){
        jwSemesterCourseKctkXqService.updateFylx(jwSemesterCourseKctkXq);
        return  ApiResult.ok();
    }
}

