package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.CommodityInformationDto;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.commodity.CommodityInformationService;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.vo.CommodityInformationVo;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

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

    @PostMapping("add")
    public ApiResult add(@RequestBody CommodityInformation commodityInformation){
        if (commodityInformation.getOrganizationId()==null){
            commodityInformation.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        }
        commodityInformationService.add(commodityInformation);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody CommodityInformation commodityInformation){
        commodityInformationService.update(commodityInformation);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody CommodityInformation commodityInformation){
        commodityInformationService.delete(commodityInformation);
        return  ApiResult.ok();
    }

    @PostMapping("audit")
    public ApiResult audit(@RequestBody CommodityInformation commodityInformation){
        commodityInformationService.audit(commodityInformation);
        return  ApiResult.ok();
    }

    @PostMapping("xgsjzt")
    public void xgsjzt(@RequestBody CommodityInformation commodityInformation){
        commodityInformationService.saveOrUpdate(commodityInformation);
    }
    @PostMapping("dlzb1")
    public ApiResult dlzb1(){
        List<CommodityInformationDto> dlzb1 = commodityInformationService.dlzb1();

        return  ApiResult.ok();
    }

    @PostMapping("dlzb2")
    public ApiResult dlzb2(){
        List<CommodityInformationDto> dlzb1 = commodityInformationService.dlzb2();
        return  ApiResult.ok();
    }
    @PostMapping("dlzb3")
    public ApiResult dlzb3(@RequestBody CommodityInformationVo vo){
        List<CommodityInformationDto> dlzb1 = commodityInformationService.dlzb3(vo);
        return  ApiResult.ok();
    }
    @PostMapping("dlzb4")
    public ApiResult dlzb4( @RequestBody CommodityInformationVo vo){
        List<CommodityInformationDto> dlzb1 = commodityInformationService.dlzb4(vo);
        return  ApiResult.ok();
    }
}

