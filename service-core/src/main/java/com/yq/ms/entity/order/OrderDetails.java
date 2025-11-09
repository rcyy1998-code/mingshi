package com.yq.ms.entity.order;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 商品-订单详细信息
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_order_details")
public class OrderDetails  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    private Long orderId;

    /**
     * 学员id
     */
    private Long studentId;

    /**
     * 商品id
     */
    private Long glId;
    @TableField(exist = false)
    private String glName;
    @TableField(exist = false)
    private String glImg;

    /**
     * 规格id
     */
    private Long specificationsId;
    @TableField(exist = false)
    private String specificationsName;


    /**
     * 数量
     */
    private Integer number;

    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 现价
     */
    private BigDecimal currentPrice;

    /**
     * 退款金额
     */
    private BigDecimal refundPrice;

    /**
     * 邮费
     */
    private BigDecimal postageMoney;


    /**
     * 取货方式：0-邮寄，1-自提
     */
    private Integer yjfs;

    /**
     * 领取地址
     */
    private String lqdz;

    /**
     * 有效天数
     */
    private Integer yxts;
    /**
     * 失效时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date sxsj;

    /**
     * 退货按钮设置：0-可退货  1-不可退货
     */
    private Integer thansz;
}
