package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.KcjhDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseKcdg;
import com.yq.ms.service.jw.JwSemesterCourseKcdgService;
import com.yq.ms.vo.KcjhVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-课程大纲 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-09-05
 */
@RestController
@RequestMapping("/jw-semester-course-kcdg")
public class JwSemesterCourseKcdgController {

    @Resource
    JwSemesterCourseKcdgService jwSemesterCourseKcdgService;

    @PostMapping("get")
    public ApiResult get(@RequestBody JwSemesterCourseKcdg  jwSemesterCourseKcdg){
        JwSemesterCourseKcdg jwSemesterCourseKcdg1 = jwSemesterCourseKcdgService.get(jwSemesterCourseKcdg);
        return  ApiResult.ok().data(jwSemesterCourseKcdg1);
    }
    @PostMapping("update")
    public ApiResult update(@RequestBody JwSemesterCourseKcdg jwSemesterCourseKcdg){
        jwSemesterCourseKcdgService.update(jwSemesterCourseKcdg);
        return  ApiResult.ok();
    }
}

