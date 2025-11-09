package com.yq.ms.entity.contestAndactivity.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.Fraction;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class AttendanceModel extends Attendance {
    /**
     * 赛事类型   0-杯赛   1-联赛
     */
    private Integer contestType;
    /**
     * 报名ID
     */
    private Long contestFormId;

    /**
     * 名次
     */
    private String ranking;


    /**
     * 1晋级，-1淘汰
     */
    private Integer state;



    /**
     * 赛事名称
     */
    private String contestName;

    /**
     *  参赛类型：   1-个人  2-团体
     */
    private Integer entryType;

    /**
     * 当前赛点
     */
    private String pointName;

    /**
     * 团长/成员名
     */
    private String userName;
    private String stuName;

    /**
     * 电话
     */
    private String phone;
    /**
     * 打分次数
     */
    private Integer judgeTimes;
    /**
     * 打分方式名
     */
    private String judgeTypeName;
    /**
     * 打分方式id
     */
    private Integer judgeTypeId;


    /**
     * 分组名称
     */
    private String  groupName;
    /**
     * 考场名称
     */
    private String roomName;
    /**
     * 打分方式
     */
    private String formula;
    /**
     * 打分开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date scoringMethodBegin;

    private Integer scoringMethodTime;
    /**
     * 打分结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date scoringMethodOver;

    /**
     * 评分列表
     */
    private List<Fraction> fra;
    /**
     * 总分
     */
    private BigDecimal totalScore;
    /**
     * 1-待晋级  2-待淘汰  0-待晋级
     */
    private Long  proposed;


    /**
     * 组别名
     */
    private String registrationGroupName;

    /**
     * 组别下面的类别名
     */
    private String registrationGroupTypeName;
    /**
     * 阵地名
     */
    @TableField(exist = false)
    private String positionName;
    /**
     * 所在区域
     */
    private String areaName;
    /**
     * 所属赛区
     */
    private String zoneName;

    private List<ActivityData> activityData;
    /**
     * 是否批量上传  0-不是  1-是
     */
    private Integer isBatch;
}
