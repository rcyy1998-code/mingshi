package com.yq.ms.entity.teacher;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 老师-大类专业
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_teacher_jw_speciality")
public class TeacherJwSpeciality extends BaseEntity {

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
     * 从业资格证
     */
    private String s1;

    /**
     * 教师标签
     */
    private String s2;

    /**
     * 教师简介
     */
    private String s3;

    /**
     * 社会职务
     */
    private String s4;

    /**
     * 教学成果
     */
    private String s5;

    /**
     * 相关荣誉
     */
    private String s6;

    /**
     * 最高职称
     */
    private String s7;

    /**
     * 最高职称证明材料
     */
    private String s8;

    /**
     * 资质证明佐证材料
     */
    private String s9;


    //班型
    @TableField(exist = false)
    private List<TeacherJwSpecialityBx> list;
}
