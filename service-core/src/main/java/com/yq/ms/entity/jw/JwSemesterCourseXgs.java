package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-学期-课程-学管师
 * </p>
 *
 * @author zh
 * @since 2024-08-19
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_xgs")
public class JwSemesterCourseXgs  extends BaseEntity {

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
     * 学管师id
     */
    private Long teacherId;



}
