package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.KckcDto;
import com.yq.ms.dto.WdkcDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwSemesterCourseKcyj;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.service.jw.JwSemesterCourseKcyjService;
import com.yq.ms.vo.JwSemesterCourseKcyjVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-课程移交 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@RestController
@RequestMapping("/jw-semester-course-kcyj")
public class JwSemesterCourseKcyjController {

    @Resource
    JwSemesterCourseKcyjService jwSemesterCourseKcyjService;

    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemesterCourseKcyj jwSemesterCourseKcyj){
        jwSemesterCourseKcyjService.add(jwSemesterCourseKcyj);
        return  ApiResult.ok();
    }

    @PostMapping("page")
    public ApiResult page(@RequestBody JwSemesterCourseKcyjVo vo){
        IPage<JwSemesterCourseKcyj> page = jwSemesterCourseKcyjService.page(vo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("wdkc")
    public ApiResult wdkc(){
        List<WdkcDto> wdkc = jwSemesterCourseKcyjService.wdkc();
        return  ApiResult.ok().data(wdkc);
    }

    @PostMapping("kckc")
    public ApiResult kckc(@RequestBody JwSemesterCourseKcyj jwSemesterCourseKcyj){
        List<KckcDto> kckc = jwSemesterCourseKcyjService.kckc(jwSemesterCourseKcyj);
        return  ApiResult.ok().data(kckc);
    }
}

