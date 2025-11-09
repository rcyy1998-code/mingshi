package com.yq.ms.entity.order;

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
 * 订单-协商记录
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_order_negotiation_record")
public class OrderNegotiationRecord  extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 类型：1-用户  0-机构
     * */
    private Integer type;
    /**
     * 订单id
     */
    private Long orderId;
    /**
     * 标题
     */
    private String title;
    /**
     * 详情描述
     */
    private String details;

    /**
     * 图片
     */
    private String imgs;


    @TableField(exist = false)
    private String organizationName;
    @TableField(exist = false)
    private String organizationImg;
    @TableField(exist = false)
    private String userName;
    @TableField(exist = false)
    private String userImg;

}
