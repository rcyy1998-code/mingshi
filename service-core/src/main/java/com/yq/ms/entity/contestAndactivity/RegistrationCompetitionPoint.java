package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 报名赛点
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_registration_competition_point")
public class RegistrationCompetitionPoint extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 是否需要邀请码   0-需要  1-不需要
     */
    private Integer isInvitationCode;

    /**
     * 邀请码数量
     */
    private Integer codeNum;

    /**
     * 0-比例晋级   1-人数晋级
     */
    private Integer isPercentageType;

    /**
     * 比例或者人数
     */
    private Integer percentageNum;

    /**
     * 赛点开展时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginDevelopTime;

    /**
     * 赛点结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overDevelopTime;

    /**
     * 报名开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginApplicationTime;

    /**
     * 报名结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overApplicationTime;

    /**
     * 0-禁用  1-启用
     */
    private Integer enable;
    /**
     * 赛点名
     */
    private String pointName;
    /**
     * 排序，越小越在上面
     */
    private Integer sort;
    /**
     * 0待晋级，1晋级，2待淘汰 -1淘汰
     */
    @TableField(exist = false)
    private Integer state;
    /**
     * 名次
     */
    @TableField(exist = false)
    private Integer ranking;

    /**
     * 1-需要弹窗  2-已经弹窗
     */
    @TableField(exist = false)
    private Integer notification;
    /**
     * 是否通过  0-未通过 1-已经通过
     */
    @TableField(exist = false)
    private Integer ispass;

    /**
     * 是否需要签到，已经签到  -1不需要签到   0-代签到 1-已经签到
     */
    @TableField(exist = false)
    private Integer isAttendance;

    /**
     * 是否需要展示签到表  0-不用 1-用
     */
    @TableField(exist = false)
    private Integer showQD;

    /**
     * 是否需要展示签打分表  0-不用 1-用
     */
    @TableField(exist = false)
    private Integer showDF;
    /**
     * 第几次
     */
    @TableField(exist = false)
    private Integer times;
}
