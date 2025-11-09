package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.DynamicZhuanfaMessage;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.DynamicZhuanfaMessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 活动 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/dynamicZhuanfaMessage")
public class DynamicZhuanfaMessageController {
    @Resource
    DynamicZhuanfaMessageService dynamicZhuanfaMessageService;

    /**
     * 点赞/取消点赞/转发
     * @param dynamicZhuanfaMessage
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody DynamicZhuanfaMessage dynamicZhuanfaMessage){
        User user = UserThreadLocal.get();
        if (dynamicZhuanfaMessage.getType()==1){
            dynamicZhuanfaMessageService.save(dynamicZhuanfaMessage);
        }else if(dynamicZhuanfaMessage.getType()==2) {
            if (dynamicZhuanfaMessage.getIsDZ()==1) {
                dynamicZhuanfaMessage.setUserId(user.getId());
                dynamicZhuanfaMessageService.save(dynamicZhuanfaMessage);
            }else
                dynamicZhuanfaMessageService.remove(new QueryWrapper<DynamicZhuanfaMessage>()
                        .eq("user_id",user.getId()).eq("dynamic_id",dynamicZhuanfaMessage.getDynamicId()).eq("type",dynamicZhuanfaMessage.getType()));
        }else if(dynamicZhuanfaMessage.getType()==3) {
            if (dynamicZhuanfaMessage.getIsDZ()==1) {
                dynamicZhuanfaMessage.setUserId(user.getId());
                dynamicZhuanfaMessageService.save(dynamicZhuanfaMessage);
            }else
                dynamicZhuanfaMessageService.remove(new QueryWrapper<DynamicZhuanfaMessage>()
                        .eq("user_id",user.getId()).eq("dynamic_id",dynamicZhuanfaMessage.getDynamicId()).eq("type",dynamicZhuanfaMessage.getType()));
        }
        return ApiResult.success();
    }
}

