package com.yq.ms.controller.commodity;


import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityReturnAddress;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.commodity.CommodityReturnAddressService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-退回地址 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@RestController
@RequestMapping("/commodity-return-address")
public class CommodityReturnAddressController {

    @Resource
    CommodityReturnAddressService commodityReturnAddressService;

    @PostMapping("get")
    public ApiResult get(@RequestBody CommodityReturnAddress commodityReturnAddress){
        if (commodityReturnAddress.getOrganizationId()==null){
            commodityReturnAddress.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        CommodityReturnAddress returnAddress = commodityReturnAddressService.get(commodityReturnAddress.getOrganizationId());
        return  ApiResult.ok().data(returnAddress);
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody CommodityReturnAddress commodityReturnAddress){
        commodityReturnAddressService.update(commodityReturnAddress);
        return  ApiResult.ok();
    }
}

