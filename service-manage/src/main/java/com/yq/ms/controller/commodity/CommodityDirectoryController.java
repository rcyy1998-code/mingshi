package com.yq.ms.controller.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.commodity.CommodityDirectory;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.commodity.CommodityDirectoryService;
import com.yq.ms.vo.CommoditySpecificationsVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-视频目录 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@RestController
@RequestMapping("/commodity-directory")
public class CommodityDirectoryController {

    @Resource
    CommodityDirectoryService commodityDirectoryService;


    @PostMapping("page")
    public ApiResult page(@RequestBody CommoditySpecificationsVo vo){
        IPage<CommodityDirectory> page = commodityDirectoryService.page(vo);
        return  ApiResult.ok().data(page);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody CommodityDirectory commodityDirectory){
        commodityDirectoryService.add(commodityDirectory);
        return  ApiResult.ok();
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody CommodityDirectory commodityDirectory){
        commodityDirectoryService.update(commodityDirectory);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody CommodityDirectory commodityDirectory){
        commodityDirectoryService.delete(commodityDirectory);
        return  ApiResult.ok();
    }
}

