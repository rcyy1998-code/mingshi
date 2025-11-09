package com.yq.ms.controller.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.basics.UserMessage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.basics.UserAddressService;
import com.yq.ms.service.basics.UserMessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 用户-消息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-09-21
 */
@RestController
@RequestMapping("/user-message")
public class UserMessageController {



    @Resource
    UserMessageService userMessageService;
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        IPage<UserMessage> page = userMessageService.page(vo);
        return  ApiResult.ok().data(page);
    }
}

