package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseBkStudent;
import com.yq.ms.service.jw.JwSemesterCourseBkStudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-补课课程-学员 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
@RestController
@RequestMapping("/jw-semester-course-bk-student")
public class JwSemesterCourseBkStudentController {

    @Resource
    JwSemesterCourseBkStudentService jwSemesterCourseBkStudentService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<JwSemesterCourseBkStudent> page = jwSemesterCourseBkStudentService.page(pageVo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody JwSemesterCourseBkStudent jwSemesterCourseBkStudent){
        jwSemesterCourseBkStudentService.add(jwSemesterCourseBkStudent);
        return  ApiResult.ok();
    }
}

