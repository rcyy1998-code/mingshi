package com.yq.ms.entity.contestAndactivity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 学生报名表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_student_registration")
public class StudentRegistration extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * 1-个人  2-团体
     */
    private Integer entryType;
    @TableField(exist = false)
    private Integer age;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 团长/学员姓名
     */
    private String stuName;

    /**
     * 学生id
     */
    private Long stuId;
    /**
     * 0-待审核  1-审核通过  2-审核拒绝
     */
    private Integer examine;
    /**
     * 审核用户
     */
    private String examineUser;
    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date examineDate;
    /**
     * 拒绝理由
     */
    private String refuseResult;
    /**
     * 身份证号
     */
    private String idCard;
    /**
     * 赛点id
     */
    private Long pointId;
    /**
     * 是否上传作品  0-没有  1-已上传
     */
    private Integer isWorks;

    /**
     * 作品审核  0-待审核   1-审核通过    2-审核拒绝
     */
    private Integer worksExamine;
    /**
     * 作品
     */
    private String works;
    /**
     * 作品审核拒绝理由
     */
    private String worksResult;
    /**
     * 审核作品人
     */
    private String worksExamineUser;
    /**
     * 作品审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date worksExamineDate;
    /**
     * 比赛报名数据
     */
    private String form;
    /**
     * 微信订单号
     */
    private String orderCode;

    /**
     * 是否批量上传  0-不是  1-是
     */
    private Integer isBatch;

    /**
     * 赛事id
     */
    private Long contestId;
    /**
     * 活动id
     */
    private Long activityId;
    /**
     * 赛区id
     */
    private Long zoneId;
    @TableField(exist = false)
    private List<SysDic> models;

    /**
     * 限制人数
     */
    @TableField(exist = false)
    private Integer limitNum;
    /**
     * 团队id
     */
    private Long  teamId;
    /**
     * 性别  男 女
     */
    private String sex;
    /**
     * 是否为团长  1-是  2-不是
     */
    private Integer  isLeader;

    /**
     *0-免费  1-收费
     */
    private Integer  isFee;
    /**
     *费用
     */
    private BigDecimal fee;

    /**
     * 线下费用
     */
    private BigDecimal feeOffline;
    /**
     * 线下收费备注
     */
    private String offlineResult;
    /**
     *付费方式  0-微信  1-线下
     */
    private Integer  feeType;
    /**
     * 线下收费账户
     */
    private String  feeBasedAccount;
    /**
     *  0-待收费  1-已收费  2-待退费  3-已退费 4-拒绝退费  5-免费通过
     */
    private Integer  feeExamine;
    /**
     * 团队成员
     */
    @TableField(exist = false)
    private List<ContestFormTeam> teams;

    /**
     * 活动名
     */
    @TableField(exist = false)
    private String activityName;
    /**
     * 登记照
     */
    private String img;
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
     * 退款时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date refundDate;
    /**
     * 上传教师
     */
    private Long  teacherId;
    /**
     * 组别id
     */
    private Long  registrationGroupId;
    /**
     * 组别下面的类别id
     */
    private Long  registrationGroupTypeId;
    /**
     * 组员人数
     */
    private Integer membersNumber;
    /**
     * 所在微信名
     */
    @TableField(exist = false)
    private String  nickname;
    /**
     * 所在微信电话
     */
    @TableField(exist = false)
    private String  nickPhone;

    /**
     * 阵地名
     */
    @TableField(exist = false)
    private String  organName;


    /**
     * 赛事名
     */
    @TableField(exist = false)
    private String  contestName;


    @TableField(exist = false)
    private Long  contestFormId;
    /**
     * 退费通过/拒绝审核人id
     */
    private Long  refundPersonId;

    /**
     * 退费通过/拒绝审核人
     */
    private String  refundPerson;
    /**
     * 申请退款原因
     */
    private String  applyRefundResult;
    /**
     * 申请退款图片
     */
    private String  applyRefundPhoto;

    /**
     * 申请退款时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date applyRefundDate;
    /**
     * 付款时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date paymentDate;
    /**
     * 0-未签到  1-已经签到
     */
    @TableField(exist = false)
    private Integer isAttendance;
    /**
     * 0-杯赛  1-联赛
     */
    @TableField(exist = false)
    private Integer contestType;

    /**
     *  是否需要上传作品 0-可上传  1-不可上传
     */
    private Integer isMustUpdate;
    /**
     * 组别名
     */
    @TableField(exist = false)
    private String registrationGroupName;
    /**
     * 类别名
     */
    @TableField(exist = false)
    private String groupCateName;

    /**
     * 赛区名
     */
    @TableField(exist = false)
    private String zoneName;

    /**
     * 是否正式报名   0-没有  1-已提交正式
     */
    private Integer isFormal;

    /**
     * 0-单个 1-多个
     */
    @TableField(exist = false)
    private Integer oneOrMore;

    /**
     * 批量报名的id
     */
    @TableField(exist = false)
    private Long batchId;

    /**
     *  限制上传 文档  视频  图片 压缩包
     */
    @TableField(exist = false)
    private String workLimit;

    @TableField(exist = false)
    private String organizationName;
    /**
     * 赛点名
     */
    @TableField(exist = false)
    private String pointName;;

    /**
     * 录入时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
