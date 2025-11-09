package com.yq.ms.entity.contestAndactivity.model;
import com.yq.ms.entity.contestAndactivity.Contest;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class MyContestModel extends Contest {
    /**
     * 赛点名
     */
    private String pointName;
    /**
     * 赛点id
     */
    private Long pointId;
    /**
     * 报名表id
     */
    private Long contestFormId;
    /**
     * 学生名
     */
    private String stuName;
    /**
     * 参赛类型  1-个人  2-团体
     */
    private Integer joinType;

    /**
     * 所属阵地
     */
    private String oranName;
    /**
     * 缴纳费用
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
     * 判断参数
     */
    private Integer type;
    /**
     * 赛点开始时间
     */
    private Date beginDevelopTime;
    /**
     * 赛点结束时间
     */
    private Date overDevelopTime;
    /**
     * 报名开始时间
     */
    private Date beginApplicationTime;
    /**
     * 报名结束时间
     */
    private Date overApplicationTime;

    /**
     * 是否晋级
     */
    private Integer isPromoted;

    /**
     * 申请退款原因
     */
    private String  applyRefundResult;
    /**
     * 申请退款图片
     */
    private String  applyRefundPhoto;
    /**
     * 学生报名表审核
     */
    private Integer  studentExamine;

    /**
     * 团队id
     */
    private Long  formTeamId;
    /**
     * 1-是  2-不是
     */
    private Integer isLeader;
    /**
     * 0-开展中  1-已结束
     */
    private Integer beginOrOver;
    /**
     * 0-未签到  1-已经签到 2-不需要签到
     */
    private Integer isAttendance;

    private String stuphone;
    private String idCard;

    /**
     * 1-可以领奖
     */
    private Integer contestOver;
    /**
     * 奖励id
     */
    private Long meritId;
    /**
     *
     */
    private Integer claimRecordId;
    /**
     * 0-不需要  1-需要
     */
    private Integer isshowcode;
    /**
     * 屏蔽晋级了而赛点还在上一级的  0-屏蔽  1-开启
     */
    private Integer  blockbutton;

    private Integer  worksExamine;

    private Integer  isWorks;

    private Date  studentCreateTime;

    /**
     * 第几级赛点
     */
    private Integer isOne;
    /**
     * 签到编码
     */
    private String codeNum;
}
