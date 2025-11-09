package com.yq.ms.controller.area;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.area.AreaCity;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.area.AreaCityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 城市表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@RestController
@RequestMapping("/area-city")
public class AreaCityController {

    @Resource
    AreaCityService areaCityService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<AreaCity> page = areaCityService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
}

