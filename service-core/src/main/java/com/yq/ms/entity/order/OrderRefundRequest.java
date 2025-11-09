package com.yq.ms.entity.order;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.math.BigDecimal;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 订单-退款申请
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_order_refund_request")
public class OrderRefundRequest  extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 订单id
     */
    private Long orderId;

    /**
     * 类型：1-退货  2-换货  3-仅退款
     */
    private Integer type;

    /**
     * 退款方式：1-微信原路返回  2-线下退款
     * */
    private Integer tkfs;

    /**
     * 退款原因
     * */
    private String tkyy;

    /**
     * 详情描述
     */
    private String details;

    /**
     * 图片
     */
    private String imgs;
    /**
     * 	0-待审核 	1-审核通过 	2-驳回
     */
    private Integer auditState;

    private Long auditUserId;
    @TableField(exist = false)
    private String auditUserName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    private String auditExplain;

    /**
     * 用户物流单号
     */
    private String yhWlNumber;

    /**
     * 用户物流名称
     */
    private String yhWlName;

    /**
     * 平台物流单号
     */
    private String ptWlNumber;

    /**
     * 平台物流单号
     */
    private String ptWlName;

    /**
     * 退款单号
     */
    private String orderRefundNumber;
    /**
     * 退款时间
     * */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date tksjTime;
    /**
     * 换货后的收货时间
     * */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date hhhshsjTime;

    @TableField(exist = false)
    private Integer orderState;
    /**
     * 退款金额
     */
    @TableField(exist = false)
    private BigDecimal refundPrice;
    /**
     * 发起人
     */
    @TableField(exist = false)
    private String fqrName;


    private Long tkrId;
}
