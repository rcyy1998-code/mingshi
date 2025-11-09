package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教务-大类专业
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_speciality")
public class JwSpeciality extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 父级id
     */
    private Long parentId;

    /**
     * 名称
     */
    private String name;

    /**
     * 类型：1-大类，2-专业，3-班型
     */
    private Integer type;

    /**
     * 机构id
     * */
    private Long organizationId;



    @TableField(exist = false)
    private Integer number;


    /**
     * 最大年龄
     * */
    private Integer ageMax;
    /**
     * 最小年龄
     * */
    private Integer ageMin;
    /**
     * 新增用户
     */
    @TableField(exist = false)
    private Integer addNumber = 0;
    /**
     * 续费用户
     */
    @TableField(exist = false)
    private Integer renewNumber = 0;
    /**
     * 流失用户
     */
    @TableField(exist = false)
    private Integer loseNumber = 0;
    /**
     * 新增用户费用总数
     */
    @TableField(exist = false)
    private BigDecimal addFee = new BigDecimal(0);
    /**
     * 续费用户费用总数
     */
    @TableField(exist = false)
    private BigDecimal renewFee = new BigDecimal(0);
    /**
     * 流失用户费用总数
     */
    @TableField(exist = false)
    private BigDecimal loseFee = new BigDecimal(0);

    @TableField(exist = false)
    private List<JwSemesterCourseUser> jwSemesterCourseUsers = new ArrayList<>();
    /**
     * 考勤比例
     */
    @TableField(exist = false)
    private BigDecimal kq;
    /**
     * 缺勤比例
     */
    @TableField(exist = false)
    private BigDecimal qq ;
    /**
     * 总人数
     */
    @TableField(exist = false)
    private Integer  sums;
    /**
     * 缺勤人数
     */
    @TableField(exist = false)
    private Integer  qqsums;
    /**
     * 考勤人数
     */
    @TableField(exist = false)
    private Integer  kqsums;

    /**
     * 大类名
     */
    @TableField(exist = false)
    private String dlm;
}
