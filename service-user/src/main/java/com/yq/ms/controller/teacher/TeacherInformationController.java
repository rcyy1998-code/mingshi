package com.yq.ms.controller.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.service.teacher.TeacherInformationService;
import com.yq.ms.vo.TeacherInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 老师信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-information")
public class TeacherInformationController {

    @Resource
    TeacherInformationService teacherInformationService;

    @PostMapping("page")
    public ApiResult page(@RequestBody TeacherInformationVo pageVo){
        IPage<TeacherInformation> page = teacherInformationService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
    @PostMapping("get")
    public ApiResult get(@RequestBody TeacherInformationVo pageVo){
        if (pageVo.getId()==null){
            pageVo.setId(UserThreadLocal.get().getTeacherId());
        }
        TeacherInformation teacherInformation = teacherInformationService.get(pageVo.getId());
        return  ApiResult.ok().data(teacherInformation);
    }
    @PostMapping("kcjslb")
    public ApiResult kcjslb(@RequestBody TeacherInformation teacherInformation){
        List<TeacherInformation> kcjslb = teacherInformationService.kcjslb(teacherInformation);
        return  ApiResult.ok().data(kcjslb);
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody TeacherInformation teacherInformation){
        teacherInformationService.update(teacherInformation);
        return  ApiResult.ok();
    }
}

