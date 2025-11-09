package com.yq.ms.entity.student;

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
 * 学生表
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_student")
public class Student extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 学生创建者ID
     */
    private Long userId;

    @TableField(exist = false)
    private String yhmc;

    /**
     * 学员姓名
     */
    private String username;

    /**
     * 学员手机号
     */
    private String mobile;

    /**
     * 头像
     */
    private String headImg;

    /**
     * 身份证
     */
    private String idCard;

    /**
     * 出生年月
     */
    private String birthday;

    /**
     * 0女, 1男
     */
    private Integer gender;

    /**
     * 所在区域
     */
    private Long regionId;
    @TableField(exist = false)
    private String regionName;

    /**
     * 联系地址
     */
    private String address;

    /**
     * 学校
     */
    private String school;

    @TableField(exist = false)
    private List<StudentExtend> list;
    /**
     * 课程数量
     */
    @TableField(exist = false)
    private Long kcSum;
    /**
     * 活动数量
     */
    @TableField(exist = false)
    private Long hdSum;
    /**
     * 赛事数量
     */
    @TableField(exist = false)
    private Long ssSum;
}
