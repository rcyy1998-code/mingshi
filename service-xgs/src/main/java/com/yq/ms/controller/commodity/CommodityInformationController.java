package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.commodity.CommodityInformationService;
import com.yq.ms.vo.CommodityInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-商品信息 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@RestController
@RequestMapping("/commodity-information")
public class CommodityInformationController {

    @Resource
    CommodityInformationService commodityInformationService;


    @PostMapping("page")
    public ApiResult page(@RequestBody CommodityInformationVo vo){
        if (vo.getOrganizationId()==null){
            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        IPage<CommodityInformation> page = commodityInformationService.page(vo);
        return  ApiResult.ok().data(page);
    }

}

