package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.service.jw.JwSemesterCourseService;
import com.yq.ms.vo.JwSemesterCourseVo;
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

    @PostMapping("cxsykc")
    public ApiResult cxsykc(@RequestBody JwSemesterCourseVo pageVo){
        IPage<JwCourse> cxsykc = jwSemesterCourseService.cxsykc(pageVo);
        return  ApiResult.ok().data(cxsykc);
    }
}

