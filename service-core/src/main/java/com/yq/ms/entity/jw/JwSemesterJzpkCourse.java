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
 * 教务-学期-集中排课-课程
 * </p>
 *
 * @author zh
 * @since 2024-07-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_jzpk_course")
public class JwSemesterJzpkCourse   extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 学期父级id
     */
    private Long semesterParentId;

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
     * 父级已排课次
     */
    private Integer ypkcfj;

    /**
     * 已排课次
     */
    private Integer ypkc;


}
