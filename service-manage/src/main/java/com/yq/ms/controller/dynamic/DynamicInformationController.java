package com.yq.ms.controller.dynamic;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.service.dynamic.DynamicInformationService;
import com.yq.ms.vo.CommodityTypeVo;
import com.yq.ms.vo.DynamicInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 动态-动态信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@RestController
@RequestMapping("/dynamic-information")
public class DynamicInformationController {

    @Resource
    DynamicInformationService dynamicInformationService;


    @PostMapping("page")
    public ApiResult page(@RequestBody DynamicInformationVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<DynamicInformation> page = dynamicInformationService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody DynamicInformation dynamicInformation){
        if (dynamicInformation.getOrganizationId()==null){
            dynamicInformation.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        dynamicInformationService.add(dynamicInformation);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody DynamicInformation dynamicInformation){
        dynamicInformationService.update(dynamicInformation);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody DynamicInformation dynamicInformation){
        dynamicInformationService.delete(dynamicInformation);
        return  ApiResult.ok();
    }
    @PostMapping("audit")
    public ApiResult audit(@RequestBody DynamicInformation dynamicInformation){
        dynamicInformationService.audit(dynamicInformation);
        return  ApiResult.ok();
    }

    @PostMapping("get")
    public ApiResult get(@RequestBody DynamicInformation dynamicInformation){
        DynamicInformation dynamicInformation1 = dynamicInformationService.get(dynamicInformation.getId());
        return  ApiResult.ok().data(dynamicInformation1);
    }
}

