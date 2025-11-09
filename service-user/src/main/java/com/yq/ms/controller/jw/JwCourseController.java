package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.service.jw.JwCourseService;
import com.yq.ms.vo.JwCourseVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-课程信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
@RestController
@RequestMapping("/jw-course")
public class JwCourseController {

    @Resource
    JwCourseService jwCourseService;

    @PostMapping("get")
    public ApiResult get(@RequestBody JwCourseVo vo){
        JwCourse course = jwCourseService.get(vo.getId());
        return  ApiResult.ok().data(course);
    }

    @PostMapping("byId")
    public ApiResult byId(@RequestBody JwCourseVo vo){
        JwCourse course = jwCourseService.get(vo.getId());
        return  ApiResult.ok().data(course);
    }
}

