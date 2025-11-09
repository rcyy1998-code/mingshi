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
 * 评委打分创建表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_judges")
public class Judges extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 0-杯赛  1-联赛
     */
    private Integer contestType;

    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 最低分数设置
     */
    private BigDecimal minimumScore;

    /**
     * 关联设备
     */
    private String associatedDevices;

    /**
     * 打分方式id
     */
    private Long scoringMethodId;

    /**
     * 打分次数
     */
    private Integer scoringMethodTime;

    /**
     * 打分时间开始
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date scoringMethodBegin;

    /**
     * 打分时间结束
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date scoringMethodOver;

    /**
     * 分组和评委
     */
    @TableField(exist = false)
    private List<ExaminationRoom> examinationRooms;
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
     * 组别id
     */
    private Long registrationGroupId;
    /**
     * 分组名
     */
    @TableField(exist = false)
    private String groupName;
    /**
     * 组别下面的类别名
     */
    @TableField(exist = false)
    private String categoryName;
    /**
     * 组别下面的类别id
     */
    private Long registrationGroupTypeId;
    /**
     * 阵地id
     */
    private Long  positionId;

    /**
     *  参赛类型：  1-全部  2-个人  3-团体
     */
    private Integer entryType;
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
     * 赛事头像
     */
    @TableField(exist = false)
    private String img;

    /**
     * 打分方式
     */
    @TableField(exist = false)
    private String mathName;

    /**
     * 一级id
     */
    @TableField(exist = false)
    private Long oneContestId;

    @TableField(exist = false)
    private Integer roomEntryType;
}
