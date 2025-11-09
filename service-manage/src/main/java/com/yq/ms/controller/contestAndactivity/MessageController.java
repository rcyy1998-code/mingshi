package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.Message;
import com.yq.ms.entity.contestAndactivity.MessageConfirm;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.contestAndactivity.MessageConfirmService;
import com.yq.ms.service.contestAndactivity.MessageService;
import com.yq.ms.service.contestAndactivity.RegistrationCompetitionPointService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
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
    ContestService contestService;
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;
    /**
     * 消息添加
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody Message message){
        if (!Objects.isNull(message.getId())){
            Long contestExtendId = message.getContestExtendId();
            RegistrationCompetitionPoint byId = registrationCompetitionPointService.getById(contestExtendId);
            List<RegistrationCompetitionPoint> list = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                    .eq("contest_id", byId.getContestId())
                    .orderByAsc("create_time"));

            RegistrationCompetitionPoint contestId = registrationCompetitionPointService.getOne(new QueryWrapper<RegistrationCompetitionPoint>()
                    .eq("contest_id", byId.getContestId())
                    .eq("enable", 1));
            if (byId.getId().equals(contestId.getId()))
                throw new MyException("该赛点开启中，消息提示不能修改");
            int j = 0;
            int k = 0;
            for (int i = 0;i<list.size();i++){
                if (list.get(i).getId().equals(contestId.getId())){
                    j = i;
                    continue;
                }
                if (list.get(i).getId().equals(byId.getId())){
                    k = i;
                    continue;
                }
            }
            if (j>k)
                throw new MyException("该赛点的后续赛点已经开启，消息提示不能修改");
        }else {
            List<Message> list = messageService.list(new QueryWrapper<Message>()
                    .eq("contest_id", message.getContestId()).eq("contest_extend_id", message.getContestExtendId()));
            if (!list.isEmpty())
                throw new MyException("该赛点消息已经设置，请勿重复设置!!!");
        }
        boolean save = messageService.saveOrUpdate(message);
        return ApiResult.success(save);
    }

    @PostMapping("remove")
    public ApiResult remove(@RequestBody Message message){
        Message byId1 = messageService.getById(message);
        Long contestExtendId = byId1.getContestExtendId();
        RegistrationCompetitionPoint byId = registrationCompetitionPointService.getById(contestExtendId);
        RegistrationCompetitionPoint contestId = registrationCompetitionPointService.getOne(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", byId.getContestId())
                .eq("enable", 1));
        List<RegistrationCompetitionPoint> list = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", byId.getContestId())
                .orderByAsc("create_time"));
        if (byId.getId().equals(contestId.getId()))
            throw new MyException("该赛点开启中，消息提示不能修改");
        int j = 0;
        int k = 0;
        for (int i = 0;i<list.size();i++){
            if (list.get(i).getId().equals(contestId.getId())){
                j = i;
                continue;
            }
            if (list.get(i).getId().equals(byId.getId())){
                k = i;
                continue;
            }
        }
        if (j>k)
            throw new MyException("该赛点的后续赛点已经开启，消息提示不能修改");
        messageService.removeById(message);
        return ApiResult.success();
    }

    @PostMapping("list")
    public ApiResult list(@RequestBody EventDynamicsModel message){
        Page<Message> page = new Page<>(message.getPage(), message.getSize());
        page =  messageService.page(page,new QueryWrapper<Message>().eq("contest_id",message.getContestId()));
        //List<Message> extend = messageService.list(new QueryWrapper<Message>()
               // .eq("position_id", message.getPositionId())
         //       .eq("contest_id",message.getContestId()));
        if (page.getRecords().size()>0){
            for (Message message1 : page.getRecords()) {
                Contest byId = contestService.getById(message1.getContestId());
                RegistrationCompetitionPoint byId1 = registrationCompetitionPointService.getById(message1.getContestExtendId());
                message1.setContestName(byId.getContestName());
                message1.setPointName(byId1.getPointName());
            }
        }
        return ApiResult.success(page);
    }

    /**
     *  报名表
     * @param model
     * @return
     */
    @PostMapping("page")
    public ApiResult pages(@RequestBody EventDynamicsModel model){
        IPage<MessageConfirm> page =  messageConfirmService.pages(model);
        return ApiResult.success(page);
    }


}

