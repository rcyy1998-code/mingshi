package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-教室-每周-每日-排课安排
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_classroom_weekly_day_time")
public class JwClassroomWeeklyDayTime extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 教室id
     */
    private Long classroomId;

    /**
     * 星期几id
     */
    private Long weeklyDayId;
    /**
     * 周几:1-周一
     */
    private Integer sksjNumber;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skkssj;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skjssj;

    /**
     * 上课时长
     */
    private Integer sksc;

    /**
     * 间隔休息时间
     */
    private Integer jgxxsj;


}
