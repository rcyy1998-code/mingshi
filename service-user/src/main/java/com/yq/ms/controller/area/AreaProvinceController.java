package com.yq.ms.controller.area;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.area.AreaProvince;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.area.AreaProvinceService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 省份表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@RestController
@RequestMapping("/area-province")
public class AreaProvinceController {

    @Resource
    AreaProvinceService areaProvinceService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<AreaProvince> page = areaProvinceService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
}

