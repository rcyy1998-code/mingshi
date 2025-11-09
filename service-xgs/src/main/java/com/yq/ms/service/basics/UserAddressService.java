package com.yq.ms.service.basics;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.common.PageVo;

/**
 * <p>
 * 用户收货地址 服务类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
public interface UserAddressService extends IService<UserAddress> {

    void add(UserAddress userAddress);
    void update(UserAddress userAddress);
    void delete(UserAddress userAddress);
    void updateType(UserAddress userAddress);
    IPage<UserAddress> page(PageVo vo);
}
