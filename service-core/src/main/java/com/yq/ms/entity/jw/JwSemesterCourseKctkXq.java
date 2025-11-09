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
 * 教务-学期-课程-课程退课_详情
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester_course_kctk_xq")
public class JwSemesterCourseKctkXq extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 课程退课id
     */
    private Long kctkId;

    /**
     * 之前报名信息
     */
    private Long zqbmxxId;

    /**
     * 调课之后的报名信息
     */
    private Long tkzhbmxxId;
    /**
     * 操作方式：1-退款 2-调课
     */
    private Integer czfs;
    /**
     * 费用类型：0-既不退款也不补交	1-线下补交	2-线上补交	3-线上返还	4-线下返回
     */
    private Integer fylx;

    /**
     * 原课程费用
     */
    private BigDecimal ykcfy;

    /**
     * 移交课程费用
     */
    private BigDecimal yjkcfy;

    /**
     * 金额
     */
    private BigDecimal je;

    /**
     * 备注
     */
    private String bz;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 学员id
     */
    private Long studentId;

    /**
     * 退款或者支付的订单号
     * */
    private String orderCode;
    /**
     * 支付状态：null-待处理  0-未支付  1-已支付
     * */
    private Integer payState;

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
     * 操作用户id
     */
    private Long czyhUserId;
    @TableField(exist = false)
    private String czyhUseName;//操作人
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date czsj;//操作时间

    @TableField(exist = false)
    private String studentName;
    @TableField(exist = false)
    private String studentPhone;

    @TableField(exist = false)
    private String semesterName;
    @TableField(exist = false)
    private String organizationName;
    @TableField(exist = false)
    private String courseName;
    @TableField(exist = false)
    private String teacherName;
    @TableField(exist = false)
    private String dlName;
    @TableField(exist = false)
    private String zyName;
    @TableField(exist = false)
    private String bxName;

    //1-待处理  2-已退款  3-已调课 4-等待线上补交费用
    @TableField(exist = false)
    private Integer kczt;

    @TableField(exist = false)
    private Integer payType;

}
