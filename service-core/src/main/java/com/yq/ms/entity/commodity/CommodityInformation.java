package com.yq.ms.entity.commodity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 商品-商品信息
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_commodity_information")
public class CommodityInformation  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    private Long organizationId;
    @TableField(exist = false)
    private String organizationName;
    /**
     * 类型：1-考级商品 2-教辅商品  3-其它商品
     */
    private Integer type;

    /**
     * 类型id
     */
    private Long typeId;
    @TableField(exist = false)
    private String typeName;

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

    /**
     * 商品图片
     */
    private String img;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 展示对象：0-全部  1-用户 2-教师
     */
    private Integer zsdx;

    /**
     * 退货按钮设置：0-可退货  1-不可退货
     */
    private Integer thansz;

    /**
     * 上架状态：0-上架  1-下架
     */
    private Integer sjzt;

    /**
     * 排序
     */
    private Integer px;

    /**
     * 商品介绍
     */
    private String details;

    /**
     * 有效时间-开始
     */
    private Date yxsjks;

    /**
     * 有效时间-结束
     */
    private Date yxsjjs;

    /**
     * 取货方式：0-邮寄，1-自提
     */
    private Integer yjfs;

    /**
     * 邮费
     */
    private BigDecimal yf;

    /**
     * 领取地址
     */
    private String lqdz;

    /**
     * 有效天数
     */
    private Integer yxts;

    /**
     * 原价
     */
    private BigDecimal originalPrice;

    /**
     * 现价
     */
    private BigDecimal currentPrice;

    private Integer auditState;

    private Long auditUserId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    private String auditExplain;

    private Integer newest;

    private Long uniqueId;
    /**
     * 0-视频  1-文档
     */
    private Integer isVideo;
    /**
     * 文档地址
     */
    private String wddz;


    @TableField(exist = false)
    private List<CommodityDirectory> list1;
    @TableField(exist = false)
    private List<CommoditySpecifications> list2;

    @TableField(exist = false)
    private Long shId;
    @TableField(exist = false)
    private Integer shzt;
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date shsj;
    @TableField(exist = false)
    private String shly;

    @TableField(exist = false)
    private Integer bm;
    @TableField(exist = false)
    private Integer sc;
    @TableField(exist = false)
    private Integer sfsc;
    /**
     * 购买人数
     */
    @TableField(exist = false)
    private Long gmrs;
}
