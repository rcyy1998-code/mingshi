package com.yq.ms.entity.jw;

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
 * 教务-学期-课程-用户-请假记录
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_user_qj")
public class JwSemesterCourseUserQj  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 时间表id
     */
    private Long timetableId;

    /**
     * 学生id
     */
    private Long studentId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 请假理由
     */
    private String ly;


}
