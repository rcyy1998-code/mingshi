package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-课程-时间表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@RestController
@RequestMapping("/jw-semester-course-timetable")
public class JwSemesterCourseTimetableController {

    @Resource
    JwSemesterCourseTimetableService jwSemesterCourseTimetableService;

    @PostMapping("jskclb")
    public ApiResult jskclb(@RequestBody JwSemesterCourseTimetableVo jwSemesterCourseTimetableVo){
        IPage<JwSemesterCourseTimetableDto> jskclb = jwSemesterCourseTimetableService.jskclb(jwSemesterCourseTimetableVo);
        return  ApiResult.ok().data(jskclb);
    }

    @PostMapping("jskclbej")
    public ApiResult jskclbej(@RequestBody JwSemesterCourseTimetableVo jwSemesterCourseTimetableVo){
        IPage<JwSemesterCourseTimetableDto> jskclb = jwSemesterCourseTimetableService.jskclbej(jwSemesterCourseTimetableVo);
        return  ApiResult.ok().data(jskclb);
    }

    @PostMapping("cxjskc")
    public ApiResult cxjskc(@RequestBody JwSemesterCourseTimetableVo jwSemesterCourseTimetableVo){
        List<Map<String, Object>> cxjskc = jwSemesterCourseTimetableService.cxjskc(jwSemesterCourseTimetableVo);
        return  ApiResult.ok().data(cxjskc);
    }

    @PostMapping("kqjl")
    public ApiResult kqjl(@RequestBody JwSemesterCourseTimetableVo jwSemesterCourseTimetableVo){
        List<Map<String, Object>> kqjl = jwSemesterCourseTimetableService.kqjl(jwSemesterCourseTimetableVo);
        return  ApiResult.ok().data(kqjl);
    }
}

