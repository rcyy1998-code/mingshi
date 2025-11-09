package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.BatchRegistrationMessage;
import com.yq.ms.entity.contestAndactivity.BatchTeacher;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.BatchRegistrationMessageService;
import com.yq.ms.service.contestAndactivity.BatchTeacherService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 学生批量报名数据 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-08-23
 */
@RestController
@RequestMapping("/batchRegistrationMessage")
public class BatchRegistrationMessageController {
    @Resource
    BatchRegistrationMessageService batchRegistrationMessageService;
    @Resource
    BatchTeacherService batchTeacherService;

    @PostMapping("page")
    public ApiResult page (@RequestBody EventDynamicsModel eventDynamicsModel){
        BatchTeacher byId = batchTeacherService.getById(eventDynamicsModel.getId());
        //List<BatchRegistrationMessage> batchRegistrationMessages;
        Page<BatchRegistrationMessage> page = new Page<>();
        QueryWrapper wrapper =  new QueryWrapper<BatchRegistrationMessage>();
        if (!Objects.isNull(eventDynamicsModel.getPhone())&&!"".equals(eventDynamicsModel.getPhone()))
            wrapper.like("phone",eventDynamicsModel.getPhone());
        if (!Objects.isNull(eventDynamicsModel.getLike())&&!"".equals(eventDynamicsModel.getLike()))
            wrapper.like("name",eventDynamicsModel.getLike());
        if (byId.getEntryType()==2){
            wrapper.eq("batch_teacher_id", eventDynamicsModel.getId());
            wrapper.eq("is_leader",1);
            page = batchRegistrationMessageService.page(page,wrapper);
            for (BatchRegistrationMessage batchRegistrationMessage : page.getRecords()) {
                List<BatchRegistrationMessage> list = batchRegistrationMessageService
                        .list(new QueryWrapper<BatchRegistrationMessage>()
                        .eq("batch_teacher_id", eventDynamicsModel.getId())
                                .eq("is_leader",2)
                        .eq("team_name",batchRegistrationMessage.getTeamName()));
                batchRegistrationMessage.setTeam(list);
            }
        }else {
            wrapper.eq("batch_teacher_id", eventDynamicsModel.getId());
            page = batchRegistrationMessageService.page(page,wrapper);
        }
        return ApiResult.success(page);
    }

}

