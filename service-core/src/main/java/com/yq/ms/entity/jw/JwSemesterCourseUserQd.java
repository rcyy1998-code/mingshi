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
 * 教务-学期-课程-用户-签到记录
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_user_qd")
public class JwSemesterCourseUserQd  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 时间表id
     */
    private Long timetableId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 学生id
     */
    private Long studentId;

    /**
     * 签到类型：1-用户自己签到  2-学管师代签  3-教师代签
     */
    private Integer type;


}
