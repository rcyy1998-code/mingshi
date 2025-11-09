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
 * 教务-学期-课程
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course")
public class JwSemesterCourse extends BaseEntity {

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
     * 总课次
     */
    private Integer zkc;
    /**
     * 当前课次
     */
    @TableField(exist = false)
    private Integer dqkc;
    /**
     * 超出课次
     */
    private Integer cckc;

    /**
     * 课程名称
     */
    private String name;
    @TableField(exist = false)
    private Long  bmrs;

    @TableField(exist = false)
    private String  xqName;
}
