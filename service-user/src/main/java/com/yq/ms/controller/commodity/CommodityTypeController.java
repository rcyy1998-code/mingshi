package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-商品类型 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@RestController
@RequestMapping("/commodity-type")
public class CommodityTypeController {


    @Resource
    CommodityTypeService commodityTypeService;

    @PostMapping("page")
    public ApiResult page(@RequestBody CommodityTypeVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<CommodityType> page = commodityTypeService.page(vo);
        return  ApiResult.ok().data(page);
    }

}

