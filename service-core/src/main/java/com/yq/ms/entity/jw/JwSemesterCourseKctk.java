package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-学期-课程-课程退课
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_kctk")
public class JwSemesterCourseKctk extends BaseEntity {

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
     * 课程id
     */
    private Long courseId;

    /**
     * 教师id
     */
    private Long teacherId;

    /**
     * 报名人数
     */
    private Integer bmrs;

    @TableField(exist = false)
    private String semesterName;
    @TableField(exist = false)
    private String organizationName;
    @TableField(exist = false)
    private String courseName;
    @TableField(exist = false)
    private String teacherName;
    @TableField(exist = false)
    private String dlName;
    @TableField(exist = false)
    private String zyName;
    @TableField(exist = false)
    private String bxName;

}
