package com.yq.ms.controller.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.basics.BasicsHelp;
import com.yq.ms.entity.basics.BasicsMessageTemplate;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.basics.BasicsMessageTemplateService;
import com.yq.ms.vo.BasicsMessageTemplateVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 消息模版 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@RestController
@RequestMapping("/basics-message-template")
public class BasicsMessageTemplateController {

    @Resource
    BasicsMessageTemplateService basicsMessageTemplateService;

    @PostMapping("page")
    public ApiResult page(@RequestBody BasicsMessageTemplateVo vo){
        IPage<BasicsMessageTemplate> page = basicsMessageTemplateService.page(vo);
        return  ApiResult.ok().data(page);
    }
}

