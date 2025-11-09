package com.yq.ms.entity.jw;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期信息
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_jw_semester")
public class JwSemester  extends BaseEntity {

    private static final long serialVersionUID = 1L;



    private Long organizationId;

    private String name;
    /**
     * 类型：1-正常学期  2-课程超出后的排课学期   3-学员请假后的补课学期
     * */
    private Integer type;

    /**
     * 状态：0-排课中 1-报名中 2-上课中 3-结束  -1
     */
    private Integer state;

    /**
     * 状态：0-未生成 1-已生成
     */
    private Integer kbzt;
    /**
     * 上课开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date skksrq;

    /**
     * 上课结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date skjsrq;

    /**
     * 节假日设置：0-节假日上课  1-节假日不上课
     */
    private Integer jjrsz;

    /**
     * 报名开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bmksrq;

    /**
     * 报名结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date bmjsrq;

    /**
     * 学期id(课程超出时时集中生产的学期的父学期id/补课学期的父学期id)
     */
    private Long semesterId;

    /**
     * 排课完成：0-已完成  1-未完成
     * */
    private Integer pkwc;


    @TableField(exist = false)
    private List<JwSemesterOrganization> list;


    @TableField(exist = false)
    private List<JwSemesterFestival> jjrs;
    @TableField(exist = false)
    private List<JwSemesterCourseBk> bkkcs;
    @TableField(exist = false)
    private List<JwSemesterCourseBk> kcs;
    @TableField(exist = false)
    private String organizationName;

    //教委时间
    private String jwsj;
}
