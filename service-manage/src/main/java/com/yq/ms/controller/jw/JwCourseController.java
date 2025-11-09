package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroom;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.service.jw.JwClassroomService;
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

    @PostMapping("page")
    public ApiResult page(@RequestBody JwCourseVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<JwCourse> page = jwCourseService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody JwCourse jwCourse){
        if (jwCourse.getOrganizationId()==null){
            jwCourse.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        jwCourseService.add(jwCourse);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody JwCourse jwCourse){
        jwCourseService.update(jwCourse);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwCourse jwCourse){
        jwCourseService.delete(jwCourse);
        return  ApiResult.ok();
    }

    @PostMapping("get")
    public ApiResult get(@RequestBody JwCourseVo vo){
        JwCourse course = jwCourseService.get(vo.getId());
        return  ApiResult.ok().data(course);
    }
}

