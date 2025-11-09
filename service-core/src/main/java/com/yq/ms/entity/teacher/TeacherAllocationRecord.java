package com.yq.ms.entity.teacher;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.annotation.Resource;

/**
 * <p>
 * 老师-分配记录
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_teacher_allocation_record")
public class TeacherAllocationRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 教师id
     */
    private Long teacherId;

    /**
     * 阵地id
     */
    private Long organizationId;
    @TableField(exist = false)
    private String organizationName;

    /**
     * 教师类型：1-教师，2-学管师，3-名师
     */
    private Integer teacherType;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overTime;

    /**
     * 类型：1-阵地创建，2-平台分配  3-机构申请
     */
    private Integer type;

    /**
     * 申请理由
     * */
    private String sqly;

    /**
     * 申请状态：0-审核中，1-审核通过，2-审核不通过
     */
    private Integer auditState;

    /**
     * 审核时间
     */
    private Date auditTime;

    /**
     * 审核人
     */
    private Long auditUserId;

    /**
     * 审核说明
     */
    private String auditExplain;


}
