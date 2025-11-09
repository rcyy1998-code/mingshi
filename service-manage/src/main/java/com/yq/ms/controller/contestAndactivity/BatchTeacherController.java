package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.BatchTeacher;
import com.yq.ms.entity.contestAndactivity.ClaimRecord;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.BatchTeacherService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * <p>
 * 教师批量上传数据 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-08-23
 */
@RestController
@RequestMapping("/batchTeacher")
public class BatchTeacherController {
    @Resource
    BatchTeacherService batchTeacherService;

    @PostMapping("page")
    public ApiResult page (@RequestBody EventDynamicsModel eventDynamicsModel){
        IPage<BatchTeacher> pages = new Page<>(eventDynamicsModel.getPage(), eventDynamicsModel.getSize());
        QueryWrapper<BatchTeacher> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(eventDynamicsModel.getLike())&&!"".equals(eventDynamicsModel.getLike()))
            wrapper.like("teacher_name",eventDynamicsModel.getLike());
        if (!Objects.isNull(eventDynamicsModel.getPhone())&&!"".equals(eventDynamicsModel.getPhone()))
            wrapper.like("phone",eventDynamicsModel.getPhone());
        if (!Objects.isNull(eventDynamicsModel.getContestName())&&!"".equals(eventDynamicsModel.getContestName()))
            wrapper.like("contest_name",eventDynamicsModel.getContestName());
        if (!Objects.isNull(eventDynamicsModel.getOrganizationId()))
            wrapper.eq("position_id",eventDynamicsModel.getOrganizationId());
        wrapper.orderByDesc("create_time");
        pages = batchTeacherService.page(pages,wrapper);
        return ApiResult.success(pages);
    }


}

