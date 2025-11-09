package com.yq.ms.controller.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.basics.BasicsBanner;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.service.basics.BasicsBannerService;
import com.yq.ms.vo.BasicsBannerVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 基础信息-banner 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@RestController
@RequestMapping("/basics-banner")
public class BasicsBannerController {


    @Resource
    BasicsBannerService basicsBannerService;

    @PostMapping("page")
    public ApiResult page(@RequestBody BasicsBannerVo vo){
        IPage<BasicsBanner> page = basicsBannerService.page(vo);
        return  ApiResult.ok().data(page);
    }

}

