package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.KcjhDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.service.jw.JwSemesterCourseService;
import com.yq.ms.vo.JwSemesterCourseVo;
import com.yq.ms.vo.KcjhVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@RestController
@RequestMapping("/jw-semester-course")
public class JwSemesterCourseController {

    @Resource
    JwSemesterCourseService jwSemesterCourseService;

    @PostMapping("cckc")
    public ApiResult cckc(@RequestBody JwSemesterCourse jwSemesterCourse){
        List<Map<String,Object>> cckc = jwSemesterCourseService.cckc(jwSemesterCourse);
        return  ApiResult.ok().data(cckc);
    }

    @PostMapping("kcjh")
    public ApiResult kcjh(@RequestBody KcjhVo vo){
        IPage<KcjhDto> kcjh = jwSemesterCourseService.kcjh(vo);
        return  ApiResult.ok().data(kcjh);
    }
    @PostMapping("kcjhxq")
    public ApiResult kcjhxq(@RequestBody KcjhVo vo){
        KcjhDto kcjhxq = jwSemesterCourseService.kcjhxq(vo);
        return  ApiResult.ok().data(kcjhxq);
    }
    @PostMapping("cxsykc")
    public ApiResult cxsykc(@RequestBody JwSemesterCourseVo pageVo){
        IPage<JwCourse> cxsykc = jwSemesterCourseService.cxsykc(pageVo);
        return  ApiResult.ok().data(cxsykc);
    }
}

