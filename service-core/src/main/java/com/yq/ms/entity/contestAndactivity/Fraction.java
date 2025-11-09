package com.yq.ms.entity.contestAndactivity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 打分详情表（多次打分）
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_fraction")
public class Fraction extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * 报名表id
     */
    private Long contestFormId;

    /**
     * 评委id
     */
    private Long userId;

    /**
     * 评委名
     */
    private String userName;

    /**
     * 第几次打分
     */
    private Integer times;

    /**
     *  参赛类型：  1-个人   2-团体
     */
    private Integer entryType;
    /**
     * 分数
     */
    private BigDecimal score;

    /**
     * 修改分数
     */
    private BigDecimal modifyScore;

    /**
     * 修改少年宫
     */
    private Long modifyUserId;

    /**
     * 赛点id
     */
    private Long contestExtendId;
    /**
     * 组别id
     */
    private Long registrationGroupId;

    /**
     * 组别下面的类别id
     */
    private Long registrationGroupTypeId;

    @TableField(exist = false)
    private String img;
    @TableField(exist = false)
    private String stuName;
    /**
     * 签到号码
     */
    @TableField(exist = false)
    private String attendanceNumber;

    @TableField(exist = false)
    private Long positionId;
    /**
     *  异常图片
     */
    private String abnormalPhoto;
    /**
     * 异常内容
     */
    private String abnormalContent;
}
