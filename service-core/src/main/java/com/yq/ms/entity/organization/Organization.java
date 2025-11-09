package com.yq.ms.entity.organization;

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
import org.apache.commons.math3.stat.descriptive.summary.Sum;

/**
 * <p>
 * 组织/机构表
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_organization")
public class Organization extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 组织名称
     */
    private String name;

    /**
     * 机构图片
     */
    private String img;

    /**
     * 机构地址
     */
    private String address;

    /**
     * 营业时间
     */
    private String businessHours;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 负责人名称
     */
    private String principalName;

    /**
     * 负责人手机号
     */
    private String principalPhone;

    /**
     * 负责人邮箱
     */
    private String principalMailbox;

    /**
     * 少年宫介绍
     */
    private String introduce;

    /**
     * 状态:0-审核中，1-审核通过，2-审核不通过
     */
    private Integer auditState;

    /**
     * 审核人id
     */
    private Long auditUserId;

    /**
     * 审批时间
     */
    private Date auditTime;

    /**
     * 审核结果
     */
    private String auditExplain;

    /**
     * 所属区域id
     */
    private Long regionId;
    @TableField(exist = false)
    private String regionName;//区
    @TableField(exist = false)
    private Long szsfId;
    @TableField(exist = false)
    private String szsfName;//省
    @TableField(exist = false)
    private Long szsqId;
    @TableField(exist = false)
    private String szsqName;//市

    private Integer newest;

    /**
     * 唯一标识
     */
    private Long uniqueId;

    /**
     * 关联的用户id
     */
    private Long userId;

    /**
     * 阵地账号
     */
    private String zdzh;
    private String password;

    /**
     * 父级id:null-主阵地，其他-主阵地id
     */
    private Long parentId;
    @TableField(exist = false)
    private String parentName;

    @TableField(exist = false)
    private Long shId;
    @TableField(exist = false)
    private Integer shzt;
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date shsj;
    @TableField(exist = false)
    private String shly;

    /**
     * 课程数量
     */
    @TableField(exist = false)
    private Long kcSum;
    /**
     * 赛事数量
     */
    @TableField(exist = false)
    private Long ssSum;
    /**
     * 活动数量
     */
    @TableField(exist = false)
    private Long hdSum;
    /**
     * 教师数量
     */
    @TableField(exist = false)
    private Long jsSum;
    /**
     * 名师数量
     */
    @TableField(exist = false)
    private Long msSum;
}
