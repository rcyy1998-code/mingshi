package com.yq.ms.entity.contestAndactivity.model;

import com.yq.ms.entity.contestAndactivity.*;
import lombok.Data;

import java.util.List;

@Data
public class ContestModel  {
    //0-杯赛  1-联赛
    private Integer contestType;
    //阵地id
    private  Long organizationId;
    //其他参数
    private Contest contest;
    //报名赛区
    private List<AreaContestPalace> areas;

    //报名组别
    private List<RegistrationGroup> registrationGroups;

    //报名赛点
    private List<RegistrationCompetitionPoint> registrationCompetitionPoints;
    //报名模版表
    private List<SysDic> sysDics;
    //子分类赛事
    private List<ContestModel> models;
    /**
     * 再次提交
     */
    private Integer oneMore;

    /**
     *  参赛年龄段
     */
    private String ageParticipation;
    /**
     *  报名时间段
     */
    private String registrationTime;
}
