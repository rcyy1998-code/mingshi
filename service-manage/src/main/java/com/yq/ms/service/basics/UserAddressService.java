package com.yq.ms.service.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.permission.User;

import java.util.List;

/**
 * <p>
 * 用户收货地址 服务类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
public interface UserAddressService extends IService<UserAddress> {

    List<UserAddress> page(User user);
}
