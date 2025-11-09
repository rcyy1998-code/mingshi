package com.yq.ms.controller.basics;


import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.basics.BasicsBanner;
import com.yq.ms.entity.basics.BasicsConfigurationMessage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.basics.BasicsConfigurationMessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 基础信息-配置信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@RestController
@RequestMapping("/basics-configuration-message")
public class BasicsConfigurationMessageController {

    @Resource
    BasicsConfigurationMessageService basicsConfigurationMessageService;


    @PostMapping("byType")
    public ApiResult byType(@RequestBody BasicsConfigurationMessage basicsConfigurationMessage){
        BasicsConfigurationMessage basicsConfigurationMessage1 = basicsConfigurationMessageService.byType(basicsConfigurationMessage.getType());
        return  ApiResult.ok().data(basicsConfigurationMessage1);
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody BasicsConfigurationMessage basicsConfigurationMessage){
        basicsConfigurationMessageService.update(basicsConfigurationMessage);
        return  ApiResult.ok();
    }
}

