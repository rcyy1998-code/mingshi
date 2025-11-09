package com.yq.ms.controller.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.service.area.AreaAreaService;
import com.yq.ms.service.basics.UserAddressService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 用户收货地址 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@RestController
@RequestMapping("/user-address")
public class UserAddressController {



    @Resource
    UserAddressService userAddressService;

    @PostMapping("add")
    public ApiResult add(@RequestBody UserAddress userAddress){
        userAddressService.add(userAddress);
        return  ApiResult.ok();
    }
    @PostMapping("update")
    public ApiResult update(@RequestBody UserAddress userAddress){
        userAddressService.update(userAddress);
        return  ApiResult.ok();
    }
    @PostMapping("delete")
    public ApiResult delete(@RequestBody UserAddress userAddress){
        userAddressService.delete(userAddress);
        return  ApiResult.ok();
    }
    @PostMapping("updateType")
    public ApiResult updateType(@RequestBody UserAddress userAddress){
        userAddressService.updateType(userAddress);
        return  ApiResult.ok();
    }

    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<UserAddress> page = userAddressService.page(pageVo);
        return  ApiResult.ok().data(page);
    }
}

