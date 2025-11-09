package com.yq.ms.dto;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.order.OrderDetails;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class OrderDto {
    private Long id;
    private Long glId;
    private Long typeId;


    private String name;
    private String img;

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
     * 邮费
     */
    private BigDecimal postageMoney;

    /**
     * 支付时间
     */
    private Date zfsjTime;

    /**
     * 物流编号
     */
    private String wlNumber;

    /**
     * 物流名称
     */
    private String wlName;

    /**
     * 支付状态：0-未支付，1-已支付
     */
    private Integer payState;

    /**
     * 支付方式：1-微信，2-支付宝，3-线下支付
     */
    private Integer payType;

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
     * 类型名称
     */
    private String typeName;
    /**
     * 大类
     */
    private String dlName;
    /**
     * 专业
     */
    private String zyName;
    /**
     * 商品分类
     */
    private String spfl;
    /**
     * 用户名称
     */
    private String userName;
    /**
     * 用户手机号
     */
    private String userPhone;
    /**
     * 学员名称
     */
    private String studentName;
    //身份证
    private String studentSfz;
    //机构
    private String organizationName;
    /**
     * 订单状态
     */
    private Integer orderState;
    /**
     * 录入时间
     */
    @TableField(fill = FieldFill.INSERT)//该注解表示在插入数据时开启自动生成
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    //实付
    private BigDecimal payCash;

    /**
     * 有效天数
     */
    private Integer yxts;

    /**
     * 取货方式：0-邮寄，1-自提
     */
    private Integer yjfs;

    /**
     * 领取地址
     */
    private String lqdz;

    /**
     * 失效时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date sxsj;
    /**
     * 退货按钮设置：0-可退货  1-不可退货
     */
    private Integer thansz;
    /**
     * 类型：1-退货  2-换货  3-仅退款
     */
    private Integer shType;

    /**
     * 类型：1-退货  2-换货  3-仅退款
     */
    private Integer cateType;

    private Integer isVideo;
}
