package com.yq.ms.controller.area;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.permission.Permission;
import com.yq.ms.service.area.AreaAreaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 区域表 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@RestController
@RequestMapping("/area-area")
public class AreaAreaController {

    @Resource
    AreaAreaService areaAreaService;

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<AreaArea> page = areaAreaService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
}

