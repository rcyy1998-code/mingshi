package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 现场领取地址
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_address_merit")
public class AddressMerit extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 所属奖励的id
     */
    private Long meritId;

    /**
     * 现场领取所在区
     */
    private String area;

    /**
     * 现场领取所在地址
     */
    private String address;


}
