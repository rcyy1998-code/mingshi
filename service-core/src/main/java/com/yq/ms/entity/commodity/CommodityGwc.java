package com.yq.ms.entity.commodity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * <p>
 * 商品-购物车
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_commodity_gwc")
public class CommodityGwc extends BaseEntity {

    private static final long serialVersionUID = 1L;



    private Long commodityId;
    private Long userId;

    @TableField(exist = false)
    private List<Long> commodityIds;
}
