package com.yq.ms.mapper.basics;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.basics.UserAddress;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 * 用户收货地址 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
public interface UserAddressMapper extends BaseMapper<UserAddress> {


    @Update("UPDATE t_user_address SET type=1 WHERE user_id=#{userId}")
    Long updateType(Long userId);
}
