package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.service.jw.JwSemesterCourseUserService;
import com.yq.ms.vo.JwSemesterCourseUserVo;
import com.yq.ms.vo.JwSemesterCourseVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学员 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@RestController
@RequestMapping("/jw-semester-course-user")
public class JwSemesterCourseUserController {

    @Resource
    JwSemesterCourseUserService jwSemesterCourseUserService;

    @PostMapping("page")
    public ApiResult page(@RequestBody JwSemesterCourseUserVo pageVo){
        IPage<JwSemesterCourseUserDto> page = jwSemesterCourseUserService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("get")
    public ApiResult get(@RequestBody JwSemesterCourseUserVo pageVo){
        JwSemesterCourseUserDto jwSemesterCourseUserDto = jwSemesterCourseUserService.get(pageVo.getId());
        return  ApiResult.ok().data(jwSemesterCourseUserDto);
    }
    @PostMapping("kcb")
    public ApiResult kcb(@RequestBody JwSemesterCourseUserVo pageVo){
        List<JwSemesterCourseUserDto> kcb = jwSemesterCourseUserService.kcb(pageVo);
        return  ApiResult.ok().data(kcb);
    }
}

