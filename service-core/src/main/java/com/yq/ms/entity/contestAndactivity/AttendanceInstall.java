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
 * 签到设置
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_attendance_install")
public class AttendanceInstall extends BaseEntity {

    private static final long serialVersionUID = 1L;
    /**
     * 0-杯赛  1-联赛
     */
    private int  contestType;
    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 签到开展时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginTime;

    /**
     * 签到结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overTime;

    /**
     * 签到编码
     */
    private String code;

    /**
     * 签到编码后面的长度
     */
    private Integer codeNum;

    /**
     * 设备选择
     */
    private String device;

    /**
     * 组别id
     */
    private Long  registrationGroupId;
    /**
     * 组别下面的类别id
     */
    private Long  registrationGroupTypeId;
    /**
     * 阵地id
     */
    private Long  positionId;
    /**
     * 赛事名
     */
    @TableField(exist = false)
    private String contestName;
    /**
     * 赛点名
     */
    @TableField(exist = false)
    private String pointName;
    /**
     * 组别名
     */
    @TableField(exist = false)
    private String registrationGroupName;
    /**
     * 类别名
     */
    @TableField(exist = false)
    private String registrationGroupTypeName;

    /**
     *联赛一级id
     */
    @TableField(exist = false)
    private String oneContest;
    @TableField(exist = false)
    private Long oneContestId;


}
