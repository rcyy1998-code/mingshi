package com.yq.ms.entity.basics;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 用户收货地址
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_user_address")
public class UserAddress extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 名称
     */
    private String name;

    /**
     * 手机号
     */
    private String phone;
    //0女, 1男
    private Integer gender;

    /**
     * 收货地址
     */
    private String address;

    /**
     * 门牌号
     */
    private String houseNumber;

    /**
     * 是否默认：0-是，1-否
     */
    private Integer type;


    private Long userId;
}
