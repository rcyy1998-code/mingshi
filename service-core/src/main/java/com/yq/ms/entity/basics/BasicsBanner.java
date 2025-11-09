package com.yq.ms.entity.basics;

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
 * 基础信息-banner
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_basics_banner")
public class BasicsBanner extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long organizationId;

    @TableField(exist = false)
    private String organizationName;
    /**
     * 图片
     */
    private String img;

    /**
     * 名称
     */
    private String name;

    /**
     * 位置:1-赛事  2-活动  3-首页
     */
    private Integer wz;

    /**
     * 关联类型：1-赛事，2-活动，3-课程，4-动态
     */
    private Integer glType;

    /**
     * 关联id
     */
    private Long glId;

    /**
     * 开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date beginTime;

    /**
     * 结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date overTime;


}
