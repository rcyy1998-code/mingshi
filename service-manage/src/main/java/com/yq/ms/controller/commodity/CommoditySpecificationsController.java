package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.commodity.CommoditySpecificationsService;
import com.yq.ms.vo.CommoditySpecificationsVo;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-商品规格 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@RestController
@RequestMapping("/commodity-specifications")
public class CommoditySpecificationsController {

    @Resource
    CommoditySpecificationsService commoditySpecificationsService;


    @PostMapping("page")
    public ApiResult page(@RequestBody CommoditySpecificationsVo vo){
        IPage<CommoditySpecifications> page = commoditySpecificationsService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody CommoditySpecifications commoditySpecifications){
        commoditySpecificationsService.add(commoditySpecifications);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody CommoditySpecifications commoditySpecifications){
        commoditySpecificationsService.update(commoditySpecifications);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody CommoditySpecifications commoditySpecifications){
        commoditySpecificationsService.delete(commoditySpecifications);
        return  ApiResult.ok();
    }
}

