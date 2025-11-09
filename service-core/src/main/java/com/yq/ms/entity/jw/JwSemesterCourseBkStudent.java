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
 * 教务-学期-课程-补课课程-学员
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_bk_student")
public class JwSemesterCourseBkStudent  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 补课id
     */
    private Long bkId;

    /**
     * 学员id
     */
    private Long studentId;

    /**
     * 课次
     */
    private Integer bkcs;
    /**
     * 类型：1-系统添加  2-手动添加
     * */
    private Integer type;
    /**
     * 学期id
     */
    @TableField(exist = false)
    private Long semesterId;

    /**
     * 机构id
     */
    @TableField(exist = false)
    private Long organizationId;

    /**
     * 课程id
     */
    @TableField(exist = false)
    private Long courseId;
    @TableField(exist = false)
    private String courseName;
    @TableField(exist = false)
    private String dlName;
    @TableField(exist = false)
    private String zyName;
    @TableField(exist = false)
    private String bxName;
    @TableField(exist = false)
    private String semesterName;
    @TableField(exist = false)
    private String studentName;
    @TableField(exist = false)
    private String studentAge;

}
