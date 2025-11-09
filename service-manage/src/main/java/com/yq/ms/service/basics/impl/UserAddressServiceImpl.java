package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.basics.UserAddress;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.basics.UserAddressMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.service.basics.UserAddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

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

    @Resource
    UserMapper userMapper;

    @Override
    public List<UserAddress> page(User user) {
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("phone",user.getPhone());
        queryWrapper.eq("type",30);
        User user1 = userMapper.selectOne(queryWrapper);
        if (user1==null){
            return new ArrayList<>();
        }

        QueryWrapper<UserAddress> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("user_id",user1.getId());
        queryWrapper2.orderByDesc("id");
        List<UserAddress> userAddresses = userAddressMapper.selectList(queryWrapper2);

        return userAddresses;
    }
}
