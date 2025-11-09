package com.yq.ms.controller.contestAndactivity;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.AddressMerit;
import com.yq.ms.service.contestAndactivity.AddressMeritService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 现场领取地址 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/addressMerit")
public class AddressMeritController {
    @Resource
    AddressMeritService addressMeritService;

    /**
     * 添加修改
     * @param addressMerit
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody AddressMerit addressMerit){
        addressMeritService.saveOrUpdate(addressMerit);
        return ApiResult.success();
    }

    /**
     * 删除
     * @param addressMerit
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody AddressMerit addressMerit){
        boolean b = addressMeritService.removeById(addressMerit);
        return ApiResult.success(b);
    }

}

