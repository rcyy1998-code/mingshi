package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.basics.UserAddressMapper;
import com.yq.ms.service.basics.UserAddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 用户收货地址 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@Service
@Transactional
public class UserAddressServiceImpl extends ServiceImpl<UserAddressMapper, UserAddress> implements UserAddressService {

    @Resource
    UserAddressMapper userAddressMapper;
    @Override
    public void add(UserAddress userAddress) {
        Long userId = UserThreadLocal.get().getId();
        if (userAddress.getType()==0){
            userAddressMapper.updateType(userId);
        }
        userAddress.setUserId(userId);
        userAddressMapper.insert(userAddress);
    }

    @Override
    public void update(UserAddress userAddress) {
        UserAddress address = userAddressMapper.selectById(userAddress.getId());
        Long userId = UserThreadLocal.get().getId();
        if (userAddress.getType()==0){
            userAddressMapper.updateType(userId);
        }
        address.setName(userAddress.getName());
        address.setPhone(userAddress.getPhone());
        address.setGender(userAddress.getGender());
        address.setAddress(userAddress.getAddress());
        address.setHouseNumber(userAddress.getHouseNumber());
        address.setType(userAddress.getType());
        userAddressMapper.updateById(userAddress);
    }

    @Override
    public void delete(UserAddress userAddress) {
        userAddressMapper.deleteById(userAddress.getId());
    }

    @Override
    public void updateType(UserAddress userAddress) {
        Long userId = UserThreadLocal.get().getId();
        userAddressMapper.updateType(userId);

        UserAddress address = userAddressMapper.selectById(userAddress.getId());
        address.setType(0);
        userAddressMapper.updateById(address);
    }

    @Override
    public IPage<UserAddress> page(PageVo vo) {
        IPage<UserAddress> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<UserAddress> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("user_id",UserThreadLocal.get().getId());
        queryWrapper.orderByDesc("id");
        userAddressMapper.selectPage(iPage,queryWrapper);

        return iPage;
    }
}
