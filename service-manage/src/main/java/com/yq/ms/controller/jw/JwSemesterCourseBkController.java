package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.CxbkkcDto;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterCourseBk;
import com.yq.ms.service.jw.JwSemesterCourseBkService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-补课课程 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
@RestController
@RequestMapping("/jw-semester-course-bk")
public class JwSemesterCourseBkController {

    @Resource
    JwSemesterCourseBkService jwSemesterCourseBkService;

    @PostMapping("cxbkkc")
    public ApiResult cxbkkc(@RequestBody JwSemesterCourseBk jwSemesterCourseBk){
        List<CxbkkcDto> cxbkkc = jwSemesterCourseBkService.cxbkkc(jwSemesterCourseBk);
        return  ApiResult.ok().data(cxbkkc);
    }
    @PostMapping("cxqrbkkc")
    public ApiResult cxqrbkkc(@RequestBody JwSemesterCourseBk jwSemesterCourseBk){
        List<JwSemesterCourseBk> cxbkkc = jwSemesterCourseBkService.cxqrbkkc(jwSemesterCourseBk);
        return  ApiResult.ok().data(cxbkkc);
    }
    @PostMapping("cxbkjg")
    public ApiResult cxbkjg(@RequestBody JwSemesterCourseBk jwSemesterCourseBk){
        List<CxbkkcDto> cxbkjg = jwSemesterCourseBkService.cxbkjg(jwSemesterCourseBk);
        return  ApiResult.ok().data(cxbkjg);
    }

    @PostMapping("cxxybkxq")
    public ApiResult cxxybkxq(@RequestBody PageVo pageVo){
        IPage<JwSemester> cxxybkxq = jwSemesterCourseBkService.cxxybkxq(pageVo);
        return  ApiResult.ok().data(cxxybkxq);
    }

}

