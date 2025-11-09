package com.yq.ms.entity.jw;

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
 * 教务-教室-每周-每日
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_classroom_weekly_day")
public class JwClassroomWeeklyDay extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 教室id
     */
    private Long classroomId;

    /**
     * 上课时间:1-周一
     */
    private Integer sksjNumber;

    /**
     * 上课时间
     */
    private String sksjName;

    /**
     * 上午10:00-12:00
     */
    private String sksjd;

    /**
     * 上课开始时间
     */
    private String skkssj;

    /**
     * 上课结束时间
     */
    private String skjssj;

    /**
     * 上课时长
     */
    private Integer sksc;

    /**
     * 间隔休息时间
     */
    private Integer jgxxsj;


}
