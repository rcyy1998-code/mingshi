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
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-学期-课程-课程移交
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_kcyj")
public class JwSemesterCourseKcyj extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 课程时间id
     */
    private Long timetableId;
    /**
     * 移交教师id
     */
    private Long yjjsId;

    @TableField(exist = false)
    private String yjjsName;
    @TableField(exist = false)
    private String yjjsPhone;

    /**
     * 被移交教师id
     */
    private Long byjjsId;
    @TableField(exist = false)
    private String byjjsName;
    @TableField(exist = false)
    private String byjjsPhone;


    /**
     * 移交原因
     */
    private String yjyy;

    /**
     * 移交图片
     */
    private String yjtp;

    /**
     * 状态:0-审核中，1-审核通过，2-审核不通过
     */
    private Integer auditState;

    private Long auditUserId;

    private Date auditTime;

    private String auditExplain;


    private Integer dqkc;
    private Integer zkc;


    @TableField(exist = false)
    private String rq;
    @TableField(exist = false)
    private Long teacherId;
    @TableField(exist = false)
    private Long courseId;
    @TableField(exist = false)
    private String courseName;
    @TableField(exist = false)
    private Long organizationId;
    @TableField(exist = false)
    private Long semesterId;


    @TableField(exist = false)
    private String dlName;
    @TableField(exist = false)
    private String zyName;
    @TableField(exist = false)
    private String bxName;
    @TableField(exist = false)
    private String organizationName;
}
