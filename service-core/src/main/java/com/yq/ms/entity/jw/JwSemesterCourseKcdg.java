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
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 * 教务-学期-课程-课程大纲
 * </p>
 *
 * @author zh
 * @since 2024-09-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_kcdg")
public class JwSemesterCourseKcdg extends BaseEntity {

    private static final long serialVersionUID = 1L;



    private Long semesterId;

    private Long organizationId;

    private Long courseId;

    private Long teacherId;
    @TableField(exist = false)
    private String teacherName;
    private String kjzl;


}
