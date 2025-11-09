package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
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
 * 教务-课程-时间表
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_timetable")
public class JwSemesterCourseTimetable extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 学期id
     */
    private Long semesterId;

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
    @TableField(exist = false)
    private String skkssjStr;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skjssj;
    @TableField(exist = false)
    private String skjssjStr;

    /**
     * 上课时长
     */
    private Integer sksc;

    /**
     * 间隔休息时间
     */
    private Integer jgxxsj;

    /**
     * 课程id
     */
    private Long courseId;
    @TableField(exist = false)
    private String courseName;

    /**
     * 教师id
     */
    private Long teacherId;
    @TableField(exist = false)
    private String teacherName;

    /**
     * 日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;

    /**
     * 年
     */
    private Integer year;

    /**
     * 月
     */
    private Integer month;

    /**
     * 日
     */
    private Integer day;

    /**
     * 当前课次
     */
    private Integer dqkc;


    @TableField(exist = false)
    private Integer djz;

    @TableField(exist = false)
    private Integer type;

    @TableField(exist = false)
    private Long timetableId;
    @TableField(exist = false)
    private Long qdId;
}
