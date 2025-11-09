package com.yq.ms.controller.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.basics.UserAddressService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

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

    @PostMapping("page")
    public ApiResult page(@RequestBody User user){
        List<UserAddress> page = userAddressService.page(user);
        return  ApiResult.ok().data(page);
    }
}

