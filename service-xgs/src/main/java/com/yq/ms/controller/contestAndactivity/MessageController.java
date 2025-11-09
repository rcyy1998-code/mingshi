package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Message;
import com.yq.ms.entity.contestAndactivity.MessageConfirm;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.MessageConfirmService;
import com.yq.ms.service.contestAndactivity.MessageService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 消息表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/message")
public class MessageController {
    @Resource
    MessageService messageService;
    @Resource
    MessageConfirmService messageConfirmService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    ContestService contestService;
//    /**
//     * 确认消息
//     * @return
//     */
//    @PostMapping("add")
//    public ApiResult add(@RequestBody MessageConfirm messageConfirm){
//        User user = UserThreadLocal.get();
//        StudentRegistration one = studentRegistrationService.getOne(new QueryWrapper<StudentRegistration>()
//                .eq("create_user_id", user.getId())
//                .eq("contest_extend_id", messageConfirm.getContestExtendId()));
//        Contest byId = contestService.getById(one.getContestId());
//        messageConfirm.setConteName(byId.getContestName());
//        messageConfirm.setContestId(one.getContestId());
//        messageConfirm.setUsername(one.getStuName());
//        messageConfirm.setPhone(one.getPhone());
//        messageConfirmService.save(messageConfirm);
//        return ApiResult.success();
//    }

    /**
     * 确认消息
     * @return
     */
    @PostMapping("add")
    public ApiResult add(){
        //MessageConfirm byId = messageConfirmService.getById(messageConfirm.getId());
        List<MessageConfirm> list = messageConfirmService.list(new QueryWrapper<MessageConfirm>()
                .eq("create_user_id", UserThreadLocal.get().getId()));
        for (MessageConfirm confirm : list) {
            StudentRegistration byId1 = studentRegistrationService.getById(confirm.getContestFormId());
            confirm.setUsername(byId1.getStuName());
            confirm.setPhone(byId1.getPhone());
            confirm.setIsConfirm(1);
            confirm.setCreateTime(new Date());
            messageConfirmService.saveOrUpdate(confirm);
        }
        return ApiResult.success();
    }

    /**
     * 消息详情
     * @param message
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody Message message){
        Message byId = messageService.getById(message.getId());
        return ApiResult.success(byId);
    }

    @PostMapping("list")
    public ApiResult list(){
        User user = UserThreadLocal.get();
        List<MessageConfirm> is_confirm = messageConfirmService.list(new QueryWrapper<MessageConfirm>()
                .eq("create_user_id", user.getId())
                .eq("is_confirm", 0));
        if (is_confirm.size()>0){
            for (MessageConfirm messageConfirm : is_confirm) {
                Message one = messageService.getOne(new QueryWrapper<Message>()
                        .eq("contest_extend_id", messageConfirm.getContestExtendId()));
                messageConfirm.setContent(one.getContent());
            }
        }
        return ApiResult.success(is_confirm);
    }
}

