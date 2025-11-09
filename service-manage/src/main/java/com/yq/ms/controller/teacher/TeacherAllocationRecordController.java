package com.yq.ms.controller.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAllocationRecord;
import com.yq.ms.entity.teacher.TeacherAppointRecord;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.service.teacher.TeacherAllocationRecordService;
import com.yq.ms.vo.TeacherAllocationRecordVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 老师-分配记录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-allocation-record")
public class TeacherAllocationRecordController {

    @Resource
    TeacherAllocationRecordService teacherAllocationRecordService;

    @PostMapping("fp")
    public ApiResult fp(@RequestBody TeacherAllocationRecord teacherAllocationRecord){
        teacherAllocationRecordService.fp(teacherAllocationRecord);
        return  ApiResult.ok();
    }
    @PostMapping("sq")
    public ApiResult sq(@RequestBody TeacherAllocationRecord teacherAllocationRecord){
        teacherAllocationRecordService.sq(teacherAllocationRecord);
        return  ApiResult.ok();
    }
    @PostMapping("audit")
    public ApiResult audit(@RequestBody TeacherAllocationRecord teacherAllocationRecord){
        teacherAllocationRecordService.audit(teacherAllocationRecord);
        return  ApiResult.ok();
    }
    @PostMapping("page")
    public ApiResult page(@RequestBody TeacherAllocationRecordVo pageVo){
        IPage<TeacherInformation> page = teacherAllocationRecordService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
}

