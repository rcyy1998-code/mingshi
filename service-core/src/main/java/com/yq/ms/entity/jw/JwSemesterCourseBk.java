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
 * 教务-学期-课程-补课课程
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_bk")
public class JwSemesterCourseBk  extends BaseEntity {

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
    @TableField(exist = false)
    private String courseName;

    /**
     * 补课人数
     */
    private Integer bkrs;

    /**
     * 最大课次
     */
    private Integer zdkc;

    /**
     * 新学期id
     */
    private Long xxqId;

    /**
     * 0-该课程不补课 1-该课程补课
     * */
    private Integer state;


    /**
     * 已排课数量
     * */
    @TableField(exist = false)
    private Integer ypksl;

}
