package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 学生报名表-扩展表  暂存批量报名数据
 * </p>
 *
 * @author shenyuqing
 * @since 2024-11-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_student_registration_extend")
public class StudentRegistrationExtend extends BaseEntity{

    private static final long serialVersionUID = 1L;

    /**
     * 1-个人  2-团体
     */
    private Integer entryType;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 团长/学员姓名
     */
    private String stuName;

    /**
     * 0-待审核  1-审核通过  2-审核拒绝
     */
    private Integer examine;

    /**
     * 拒绝理由
     */
    private String refuseResult;

    /**
     * 是否上传作品  0-没有  1-已上传
     */
    private Integer isWorks;

    /**
     * 作品审核  0-待审核   1-审核通过    2-审核拒绝
     */
    private Integer worksExamine;

    /**
     * 作品审核拒绝理由
     */
    private String worksResult;

    /**
     * 比赛报名数据
     */
    private String form;

    /**
     * 是否批量上传  0-不是  1-是
     */
    private Integer isBatch;

    /**
     * 学生id
     */
    private Long stuId;

    /**
     * 团队id
     */
    private Long teamId;

    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 赛区id
     */
    private Long zoneId;

    /**
     * 是否为团长  1-是  2-不是
     */
    private Integer isLeader;

    /**
     * 活动id
     */
    private Long activityId;

    /**
     * 0-免费  1-收费
     */
    private Integer isFee;

    /**
     * 费用
     */
    private BigDecimal fee;

    /**
     * 付费方式  0-微信  1-线下
     */
    private Integer feeType;

    /**
     * 0-待收费  1-已收费  2-待退费  3-已退费
     */
    private Integer feeExamine;

    /**
     * 登记照
     */
    private String img;

    /**
     * 微信订单号
     */
    private String orderCode;

    /**
     * 退费方式  0-线上  1-线下
     */
    private Integer refundType;

    /**
     * 0-待退费   1-同意退费  2-拒绝退费
     */
    private Integer refundExamine;

    /**
     * 退费金额
     */
    private BigDecimal refundFee;

    /**
     * 拒绝退费理由/备注
     */
    private String refundResult;

    /**
     * 上传教师
     */
    private Long teacherId;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 组别下面的类别id
     */
    private Long registrationGroupTypeId;

    /**
     * 组别id
     */
    private Long registrationGroupId;

    /**
     * 组员人数最低 2-最高4
     */
    private Integer membersNumber;

    /**
     * 男  女
     */
    private String sex;

    /**
     * 审核用户
     */
    private String examineUser;

    /**
     * 审核时间
     */
    private Date examineDate;

    /**
     * 退款时间
     */
    private Date refundDate;

    /**
     * 赛点id
     */
    private Long pointId;

    /**
     * 线下费用
     */
    private BigDecimal feeOffline;

    /**
     * 线下收款备注
     */
    private String offlineResult;

    /**
     * 申请退款原因
     */
    private String applyRefundResult;

    /**
     * 申请退款图片
     */
    private String applyRefundPhoto;

    /**
     * 付款时间
     */
    private Date paymentDate;

    /**
     * 申请退款时间
     */
    private Date applyRefundDate;

    /**
     * 退费通过/拒绝审核人id
     */
    private Long refundPersonId;

    /**
     * 退费通过/拒绝审核人
     */
    private String refundPerson;

    /**
     * 是否需要上传作品 0-可上传  1-不可上传
     */
    private Integer isMustUpdate;

    /**
     * 作品
     */
    private String works;

    /**
     * 作品审核人
     */
    private String worksExamineUser;

    /**
     * 作品审核时间
     */
    private Date worksExamineDate;

    /**
     * 是否正式报名  0-没有   1-已经报名
     */
    private Integer isFormal;

    /**
     * 线下收费账户
     */
    private String feeBasedAccount;

    @TableField(exist = false)
    private List<SysDic> models;

    /**
     * 团队成员
     */
    @TableField(exist = false)
    private List<BatchRegistrationMessage> teams;
    @TableField(exist = false)
    private String organName;
    @TableField(exist = false)
    private String zoneName;
    @TableField(exist = false)
    private String registrationGroupName;
    @TableField(exist = false)
    private String groupCateName;
    @TableField(exist = false)
    private int age;

    @TableField(exist = false)
    private Long  batchId;

}
