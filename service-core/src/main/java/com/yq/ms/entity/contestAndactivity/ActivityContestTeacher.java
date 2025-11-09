package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教师/学管师关联赛事活动
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_activity_contest_teacher")
public class ActivityContestTeacher extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 教师/学管师id
     */
    private Long teacherId;

    /**
     * 活动id
     */
    private Long activityId;
    @TableField(exist = false)
    private String activityName;
    /**
     * 赛事id
     */
    private Long contestId;

    @TableField(exist = false)
    private String contestName;

    /**
     * 一级赛事id
     */
    @TableField(exist = false)
    private Long oneContestId;
    /**
     * 一级赛事名
     */
    @TableField(exist = false)
    private String oneContestName;

    /**
     * 阵地id
     */
    private Long  positionId;

    @TableField(exist = false)
    private String positionName;
    /**
     * 0-杯赛  1-联赛  2-活动
     */
    private Integer contestType;
}
