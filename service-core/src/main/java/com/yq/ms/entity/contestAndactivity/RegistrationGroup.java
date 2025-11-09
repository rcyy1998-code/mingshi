package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 报名组别表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_registration_group")
public class RegistrationGroup extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 组别名称
     */
    private String groupName;

    /**
     * 起始年龄段
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date ageBegin;

    /**
     * 终止年龄段
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date ageOver;

    /**
     * 年龄区间起
     */
    private Integer beginTime;

    /**
     * 年龄区间止
     */
    private Integer overTime;

    /**
     * 参赛人数   0-无限制
     */
    private Integer number;

    /**
     * 添加报名类别  0-允许  1-不允许
     */
    private Integer isType;

    /**
     * 是否允许跨年龄  0-不允许  1-允许向上跨龄  2-允许向下跨龄
     */
    private Integer isCrossAge;

    /**
     * 所属赛事id
     */
    private Long contestId;

    /**
     * 组别下的类别
     * */
    @TableField(exist = false)
    private List<GroupCategory> groupCategories;
}
