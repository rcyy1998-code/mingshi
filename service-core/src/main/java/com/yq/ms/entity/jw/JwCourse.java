package com.yq.ms.entity.jw;

import java.math.BigDecimal;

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

/**
 * <p>
 * 教务-课程信息
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_course")
public class JwCourse  extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 大类id
     */
    private Long dlId;

    /**
     * 专业id
     */
    private Long zyId;

    /**
     * 班型id
     */
    private Long bxId;

    /**
     * 名称
     */
    private String name;

    /**
     * 费用
     */
    private BigDecimal fy;

    /**
     * 课程次数
     */
    private Integer kccs;

    /**
     * 上课时长
     */
    private Integer dksc;

    /**
     * 是否允许补课：0-允许  1-不允许
     */
    private Integer yxbk;

    /**
     * 考勤次数
     */
    private Integer kqcs;

    /**
     * 最小年龄
     */
    private Integer zxnl;

    /**
     * 最大年龄
     */
    private Integer zdnl;

    /**
     * 预计招生
     */
    private Integer yjzs;
    private Integer zdkkrs;

    /**
     * 咨询电话
     */
    private String zxdh;

    /**
     * 展示图片
     */
    private String img;

    /**
     * 课程须知
     */
    private String kcxz;

    /**
     * 课程介绍
     */
    private String kcjs;

    /**
     * 机构
     */
    @TableField(exist = false)
    private String organizationName;
    @TableField(exist = false)
    private String organizationAddress;
    @TableField(exist = false)
    private String classroomName;
    @TableField(exist = false)
    private String semesterName;//学期
    @TableField(exist = false)
    private String teacherName;//教师

    /**
     * 大类
     */
    @TableField(exist = false)
    private String dlName;

    /**
     * 专业
     */
    @TableField(exist = false)
    private String zyName;

    /**
     * 班型
     */
    @TableField(exist = false)
    private String bxName;
    /**
     * 报名开始日期
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bmksrq;

    /**
     * 报名结束日期
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bmjsrq;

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
    private Long glId;
    @TableField(exist = false)
    private Integer dqkc;
    @TableField(exist = false)
    private Integer zkc;

    /**
     * 日期
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;

    /**
     * 开始时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skkssj;

    /**
     * 结束时间
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skjssj;

    @TableField(exist = false)
    private Long bmrs;

    @TableField(exist = false)
    private Long jscId;

    @TableField(exist = false)
    private String xqName;
    @TableField(exist = false)
    private Long semesterId;
    @TableField(exist = false)
    private Long courseId;

    @TableField(exist = false)
    private String xckksj;
}
