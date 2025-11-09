package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.service.jw.JwSpecialityService;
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

    @PostMapping("add")
    public ApiResult add(@RequestBody CommodityType commodityType){
        if (commodityType.getOrganizationId()==null){
            commodityType.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        commodityTypeService.add(commodityType);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody CommodityType commodityType){
        commodityTypeService.update(commodityType);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody CommodityType commodityType){
        commodityTypeService.delete(commodityType);
        return  ApiResult.ok();
    }
}

