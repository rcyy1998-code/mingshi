package com.yq.ms.entity.student;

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
 * 学生-关联家长表
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_student_extend")
public class StudentExtend extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 学生
     */
    private Long studentId;

    /**
     * 家长ID
     */
    private Long parentId;

    /**
     * 类型：1-创建者，2-关联者
     */
    private Integer type;

    @TableField(exist = false)
    private String userName;
    @TableField(exist = false)
    private String userPhone;
    @TableField(exist = false)
    private String userImg;

}
