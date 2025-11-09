package com.yq.ms.controller.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.basics.BasicsHelp;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.basics.BasicsHelpService;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 基础信息-帮助 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@RestController
@RequestMapping("/basics-help")
public class BasicsHelpController {

    @Resource
    BasicsHelpService basicsHelpService;


    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        IPage<BasicsHelp> page = basicsHelpService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody BasicsHelp basicsHelp){
        basicsHelpService.add(basicsHelp);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody BasicsHelp basicsHelp){
        basicsHelpService.update(basicsHelp);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody BasicsHelp basicsHelp){
        basicsHelpService.delete(basicsHelp);
        return  ApiResult.ok();
    }
    @PostMapping("detail")
    public ApiResult detail(@RequestBody BasicsHelp basicsHelp){
        BasicsHelp byId = basicsHelpService.getById(basicsHelp);
        return  ApiResult.success(byId);
    }
}

