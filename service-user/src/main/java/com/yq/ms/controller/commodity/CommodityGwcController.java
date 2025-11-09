package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityGwc;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.commodity.CommodityGwcService;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.vo.CommodityInformationVo;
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
@RequestMapping("/commodity-gwc")
public class CommodityGwcController {


    @Resource
    CommodityGwcService commodityGwcService;

    @PostMapping("add")
    public ApiResult add(@RequestBody CommodityGwc commodityGwc){
        commodityGwcService.add(commodityGwc);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody CommodityGwc commodityGwc){
        commodityGwcService.delete(commodityGwc);
        return  ApiResult.ok();
    }

    @PostMapping("page")
    public ApiResult page(@RequestBody CommodityInformationVo pageVo){
        IPage<CommodityInformation> page = commodityGwcService.page(pageVo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("sfjrgwc")
    public ApiResult sfjrgwc(@RequestBody CommodityGwc commodityGwc){
        Integer sfjrgwc = commodityGwcService.sfjrgwc(commodityGwc);
        return  ApiResult.ok().data(sfjrgwc);
    }
}

