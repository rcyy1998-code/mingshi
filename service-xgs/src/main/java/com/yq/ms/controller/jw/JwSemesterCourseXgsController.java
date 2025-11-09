package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.dto.XgsKcDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.AreaContestPalace;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;
import com.yq.ms.service.jw.JwSemesterCourseXgsService;
import com.yq.ms.vo.XgsKcVo;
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

    @PostMapping("kclb")
    public ApiResult kclb(@RequestBody XgsKcVo xgsKcVo){
        IPage<XgsKcDto> kclb = jwSemesterCourseXgsService.kclb(xgsKcVo);

        return ApiResult.success().data(kclb);
    }


    @PostMapping("qdxy")
    public ApiResult qdxy(@RequestBody JwSemesterCourseUser jwSemesterCourseUser){
        List<QdlbDto> qdxy = jwSemesterCourseXgsService.qdxy(jwSemesterCourseUser);
        return  ApiResult.ok().data(qdxy);
    }

    @PostMapping("qdlb")
    public ApiResult qdlb(@RequestBody JwSemesterCourseUser jwSemesterCourseUser){
        List<QdlbDto> qdlb = jwSemesterCourseXgsService.qdlb(jwSemesterCourseUser);
        return  ApiResult.ok().data(qdlb);
    }

    @PostMapping("xydq")
    public ApiResult xydq(@RequestBody JwSemesterCourseUserQd jwSemesterCourseUserQd){
        jwSemesterCourseXgsService.xydq(jwSemesterCourseUserQd);
        return  ApiResult.ok();
    }
    @PostMapping("jsdq")
    public ApiResult jsdq(@RequestBody JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd){
        jwSemesterCourseXgsService.jsdq(jwSemesterCourseTeacherQd);
        return  ApiResult.ok();
    }


    @PostMapping("ryjd")
    public ApiResult ryjd(@RequestBody JwSemesterCourseUser jwSemesterCourseUser){
        jwSemesterCourseXgsService.ryjd(jwSemesterCourseUser);
        return  ApiResult.ok();
    }
}

