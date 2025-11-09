package com.yq.ms.entity.commodity;

import com.baomidou.mybatisplus.annotation.TableField;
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
 * 商品-商品类型
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_commodity_type")
public class CommodityType  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 机构id
     */
    private Long organizationId;
    @TableField(exist = false)
    private String organizationName;

    /**
     * 名称
     */
    private String name;

    /**
     * 类型：1-考级商品 2-教辅商品  3-其它商品
     */
    private Integer type;

    /**
     * 大类id
     */
    private Long dlId;
    @TableField(exist = false)
    private String dlName;

    /**
     * 专业id
     */
    private Long zyId;
    @TableField(exist = false)
    private String zyName;


    @TableField(exist = false)
    private Integer number;
}
