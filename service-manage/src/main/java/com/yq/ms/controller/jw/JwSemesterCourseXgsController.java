package com.yq.ms.controller.jw;


import com.yq.ms.dto.JwSemesterCourseXgsDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourseXgs;
import com.yq.ms.service.jw.JwSemesterCourseXgsService;
import com.yq.ms.vo.JwSemesterCourseXgsVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学管师 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-19
 */
@RestController
@RequestMapping("/jw-semester-course-xgs")
public class JwSemesterCourseXgsController {

    @Resource
    JwSemesterCourseXgsService jwSemesterCourseXgsService;

    @PostMapping("update")
    public ApiResult update(@RequestBody JwSemesterCourseXgsVo vo){
        jwSemesterCourseXgsService.update(vo);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwSemesterCourseXgsVo vo){
        jwSemesterCourseXgsService.delete(vo);
        return  ApiResult.ok();
    }

    @PostMapping("kfp")
    public ApiResult kfp(@RequestBody JwSemesterCourseXgsVo vo){
        List<JwSemesterCourseXgsDto> kfp = jwSemesterCourseXgsService.kfp(vo);
        return  ApiResult.ok().data(kfp);
    }

    @PostMapping("yfp")
    public ApiResult yfp(@RequestBody JwSemesterCourseXgsVo vo){
        List<JwCourse> yfp = jwSemesterCourseXgsService.yfp(vo);
        return  ApiResult.ok().data(yfp);
    }
}

