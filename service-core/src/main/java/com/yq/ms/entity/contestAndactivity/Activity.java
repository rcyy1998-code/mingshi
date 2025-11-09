package com.yq.ms.entity.contestAndactivity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 活动
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_activity")
public class Activity extends BaseEntity  {

    private static final long serialVersionUID = 1L;

    /**
     * 阵地id
     */
    private Long positionId;

    /**
     * 活动名称
     */
    private String activityName;

    /**
     * 招生人数
     */
    private Integer enrollmentNumber;

    /**
     * 报名人数
     */
    private Long enrollment;

    /**
     * 0-待审核  1-审核通过  2-审核拒绝
     */
    private Integer examine;

    /**
     * 拒绝理由
     */
    private String refuseResult;

    /**
     * 展示图片
     */
    private String photo;

    /**
     * 活动地点
     */
    private String address;

    /**
     * 招生年龄下限
     */
    private Integer enrollmentBegin;

    /**
     * 招生年龄上限
     */
    private Integer enrollmentOver;

    /**
     * 交通方式
     */
    private String trafficType;

    /**
     * 0-免费  1-收费
     */
    private Integer isFree;

    /**
     * 收费费用
     */
    private BigDecimal fee;

    /**
     * 咨询电话
     */
    private String phone;

    /**
     * 报名开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date entryTimeBegin;

    /**
         * 报名结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date entryTimeOver;

    /**
     * 活动开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date activityTimeBegin;

    /**
     * 活动结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date activityTimeOver;

    /**
     * 报名表id
     */
    private Long entryModelId;

    /**
     *  0-未收藏  1-已收藏
     */
    @TableField(exist = false)
    private Integer isSC;

    /**
     * 报名表名
     */
    @TableField(exist = false)
    private String entryModelName;

    /**
     * 报名人数
     */
    @TableField(exist = false)
    private Long entryNum;
    /**
     * 活动内容
     */
    private String content;
    /**
     * 报名信息
     */
    @TableField(exist = false)
    private List<SysDic> models;
    /**
     * 阵地名
     */
    @TableField(exist = false)
    private String organName;
    /**
     * 学员名
     */
    @TableField(exist = false)
    private String stuName;
    /**
     * 付费方式  0-微信  1-线下
     */
    @TableField(exist = false)
    private Integer feeType;
    /**
     * 0-待收费  1-已收费  2-待退费  3-已退费
     */
    @TableField(exist = false)
    private Integer feeExamine;

    /**
     * 退费方式  0-线上  1-线下
     */
    @TableField(exist = false)
    private Integer refundType;

    /**
     * 0-待退费   1-同意退费  2-拒绝退费
     */
    @TableField(exist = false)
    private Integer refundExamine;

    /**
     * 退费金额
     */
    @TableField(exist = false)
    private BigDecimal refundFee;

    /**
     * 报名表id
     */
    @TableField(exist = false)
    private Long contestFormId;

    /**
     * 活动状态
     */
    @TableField(exist = false)
    private Integer type;
    /**
     * 学员报名审核状态
     */
    @TableField(exist = false)
    private Integer studentExamine;

    /**
     * 申请退款原因
     */
    @TableField(exist = false)
    private String  applyRefundResult;
    /**
     * 申请退款图片
     */
    @TableField(exist = false)
    private String  applyRefundPhoto;

    /**
     * 是否签到  0-未签到 1-已签到
     */
    @TableField(exist = false)
    private Integer  isAttendance;

    @TableField(exist = false)
    private String  idCard;

    @TableField(exist = false)
    private String  stuPhone;
    /**
     * 0-开展中 1-结束
     */
    @TableField(exist = false)
    private Integer  beginOrOver;
    @TableField(exist = false)
    private Long  bmrs;

    @TableField(exist = false)
    private String  organizationName;
}
