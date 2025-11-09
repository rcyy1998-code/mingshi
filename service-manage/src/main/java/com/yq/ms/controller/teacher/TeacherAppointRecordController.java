package com.yq.ms.controller.teacher;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAppointRecord;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.service.teacher.TeacherAppointRecordService;
import com.yq.ms.vo.TeacherInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 老师-聘任记录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-appoint-record")
public class TeacherAppointRecordController {

    @Resource
    TeacherAppointRecordService teacherAppointRecordService;

    @PostMapping("updateState")
    public ApiResult updateState(@RequestBody TeacherAppointRecord teacherAppointRecord){
        teacherAppointRecordService.updateState(teacherAppointRecord);
        return  ApiResult.ok();
    }

    @PostMapping("list")
    public ApiResult list(@RequestBody PageVo vo){
        List<TeacherAppointRecord> list = teacherAppointRecordService.list(vo);
        return  ApiResult.ok().data(list);
    }
}

