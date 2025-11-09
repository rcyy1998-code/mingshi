package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 奖状创建表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_merit")
public class Merit extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 0-杯赛  1-联赛
     */
    private Integer contestType;

    /**
     * 领取方式  0-全部  1-邮寄奖状  2-线下领取
     */
    private Integer paymentType;

    /**
     * 关联赛事id
     */
    private Long contestAssociation;
    /**
     * 关联赛事名
     */
    @TableField(exist = false)
    private String contestAssociationName;
    /**
     * 赛点名
     */
    @TableField(exist = false)
    private String pointName;
    /**
     * 赛事名
     */
    @TableField(exist = false)
    private String contestName;
    /**
     * 所在区
     */
    private String area;

    /**
     * 线下领取地址或者邮寄地址
     */
    private String receiveEmail;
    /**
     * 线下领取地址
     */
    @TableField(exist = false)
    private List<AddressMerit> addressMerits;

    /**
     * 一级id
     */
    @TableField(exist = false)
    private Long oneContestId;
}
