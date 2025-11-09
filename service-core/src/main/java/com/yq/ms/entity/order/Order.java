package com.yq.ms.entity.order;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 用户订单信息冗余表
 * </p>
 *
 * @author zh
 * @since 2024-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_order")
public class Order  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 购买人id
     */
    private Long userId;

    /**
     * 指导教师id
     */
    private Long zdjsId;
    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 现价
     */
    private BigDecimal currentPrice;

    /**
     * 邮费
     */
    private BigDecimal postageMoney;

    /**
     * 支付金额
     */
    private BigDecimal payCash;

    /**
     * 支付状态：0-未支付，1-已支付
     */
    private Integer payState;

    /**
     * 支付方式：1-微信，2-支付宝，3-线下支付  9-免费
     */
    private Integer payType;

    /**
     * 类型：
     * 0-待发货
     * 1-待收货
     * 2-已收货
     * 11-用户发起退货
     * 12-用户发起换货
     * 13-用户发起仅退款
     * 21-平台同意退货
     * 22-平台同意换货
     * 23-平台同意退款
     * 31-用户上传运单号（退货）
     * 32-用户上传运单号（换货）
     * 41-平台收到货物，并退款（退货）
     * 42-平台收到货物（换货）
     * 52-平台上传运单号（换货）
     * 61-线下退货退款（退货）
     * 62-线下换货（换货）
     * 91-平台拒绝退货
     * 92-平台拒绝换货
     * 93-平台拒绝退款
     * 99-平台确认退款完成
     * 100-用户确认收货
     * 101-用户取消退货
     * 102-用户取消换货
     * 999-已失效
     */
    private Integer orderState;

    /**
     * 1-系统确认
     * */
    private Integer shlx;
    /**
     * 是否完成：0-否 1-是
     * */
    private Integer sfwc;

    /**
     * 线下支付的确认人
     */
    private Long xxzfqrrUserId;
    /**
     * 备注
     */
    private String xxzfbz;

    /**
     * 是否退款:0-否，1-是
     */
    private Integer isRefund;

    /**
     * 退款金额
     */
    private BigDecimal refundPrice;

    /**
     * 类型：	1-赛事	2-课程	3-考级商品	4-教辅商品	5-其他商品
     */
    private Integer type;

    /**
     * 订单号
     */
    private String orderCode;

    /**
     * 收货人姓名
     */
    private String consigneeName;

    /**
     * 收货人电话
     */
    private String consigneePhone;

    /**
     * 收货人地址
     */
    private String consigneeAddress;

    /**
     * 收货人门牌号
     */
    private String consigneeHouseNumber;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 用户可见：0-可见  1-不可见
     */
    private Integer yhkj;

    /**
     * 失效时间
     */
    private Date sxsjTime;

    /**
     * 支付信息
     */
    private String zfxx;

    /**
     * 支付时间
     */
    private Date zfsjTime;

    /**
     * 发货时间
     */
    private Date fhsjTime;

    private Long userXxhxId;
    /**
     * 收货时间
     */
    private Date shsjTime;

    /**
     * 物流编号
     */
    private String wlNumber;

    /**
     * 物流名称
     */
    private String wlName;

    /**
     * 申请售后中：0-否 1-是
     * */
    private Integer sqshz;
    /**
     * 类型：1-退货  2-换货  3-仅退款
     */
    private Integer shType;

    @TableField(exist = false)
    private List<OrderDetails> list;

    /**
     * 退款方式：1-微信原路返回  2-线下退款
     * */
    @TableField(exist = false)
    private Integer tkfs;
}
