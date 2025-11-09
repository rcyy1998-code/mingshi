package com.yq.ms.entity.teacher;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.annotation.Resource;

/**
 * <p>
 * 老师-大类专业-班型
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_teacher_jw_speciality_bx")
public class TeacherJwSpecialityBx extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 教师id
     */
    private Long teacherId;

    /**
     * 大类id
     */
    private Long jwSpecialityDlId;
    @TableField(exist = false)
    private String jwSpecialityDlName;

    /**
     * 专业id
     */
    private Long jwSpecialityZyId;
    @TableField(exist = false)
    private String jwSpecialityZyName;

    /**
     * 班型id
     */
    private Long jwSpecialityBxId;
    @TableField(exist = false)
    private String jwSpecialityBxName;

    /**
     * 最大年龄
     * */
    private Integer ageMax;
    /**
     * 最小年龄
     * */
    private Integer ageMin;
}
