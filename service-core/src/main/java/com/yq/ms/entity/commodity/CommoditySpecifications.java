package com.yq.ms.entity.commodity;

import java.math.BigDecimal;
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
 * 商品-商品规格
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_commodity_specifications")
public class CommoditySpecifications  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 商品id
     */
    private Long commodityId;

    /**
     * 名称
     */
    private String name;

    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 现价
     */
    private BigDecimal currentPrice;

    /**
     * 数据量
     */
    private Integer number;

    /**
     * 冻结数量
     */
    private Integer numberFreeze;

    /**
     * 序号
     */
    private Integer xh;


}
