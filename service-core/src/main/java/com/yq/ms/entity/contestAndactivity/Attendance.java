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
 * 签到表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_attendance")
public class Attendance extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 报名团长/成员id
     */
    private String enrtyId;
    /**
     * 活动id
     */
    private Long activityId;

    /**
     * 报名用户id
     */
    private Integer userId;

    /**
     * 0-待签到  1-已签到
     */
    private Integer isAttendance;
    /**
     * 签到时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date attendanceTime;
    /**
     * 签到号码
     */
    private String attendanceNumber;

    /**
     * 签到方式  0-学生签到 1-教师代签
     */
    private Integer attendanceType;

    /**
     * 0-杯赛  1-联赛  2-活动
     */
    private Integer type;

    /**
     * 赛事名
     */
    @TableField(exist = false)
    private String contestName;
    /**
     * 用户名
     */
    @TableField(exist = false)
    private String username;
    /**
     * 电话
     */
    @TableField(exist = false)
    private String mobile;
    /**
     * 身份证
     */
    @TableField(exist = false)
    private String idCard;
    /**
     * 活动名
     */
    @TableField(exist = false)
    private String activityName;
    /**
     * 考场id
     */
    private Long roomId;
    /**
     * 报名表
     */
    private Long contentFormId;

    /**
     * 组别id
     */
    private Long  registrationGroupId;
    /**
     * 组别下面的类别id
     */
    private Long  registrationGroupTypeId;

    @TableField(exist = false)
    private String sex;

    @TableField(exist = false)
    private String phone;

    @TableField(exist = false)
    private String stuName;

    @TableField(exist = false)
    private String img;

    @TableField(exist = false)
    private String wechatName;
    @TableField(exist = false)
    private String nickname;

}
