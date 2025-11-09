package com.yq.ms.entity.dynamic;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 动态-动态地址
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_dynamic_address")
public class DynamicAddress extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long dynamicId;

    /**
     * 所在地区
     */
    private String dq;

    /**
     * 地址信息
     */
    private String dzxx;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;


}
