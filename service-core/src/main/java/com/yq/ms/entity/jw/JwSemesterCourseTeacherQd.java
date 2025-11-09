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
 * 教务-学期-课程-教师-签到记录
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_teacher_qd")
public class JwSemesterCourseTeacherQd extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 时间表id
     */
    private Long timetableId;

    /**
     * 教师id
     */
    private Long teacherId;

    /**
     * 签到类型：1-自己签到  2-学管师代签 
     */
    private Integer type;

    @TableField(exist = false)
    private String lat1;
    @TableField(exist = false)
    private String lon1;


}
