package com.yq.ms.controller.contestAndactivity;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.Promotion;
import com.yq.ms.service.contestAndactivity.PromotionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 晋级表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-11
 */
@RestController
@RequestMapping("/promotion")
public class PromotionController {
    @Resource
    PromotionService promotionService;


    @PostMapping("page")
    public ApiResult page(@RequestBody Promotion promotion){
        
        return ApiResult.success();
    }


}

