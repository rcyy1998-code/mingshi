package com.yq.ms.entity.contestAndactivity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yq.ms.entity.common.BaseEntity;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 赛事表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_contest")
public class Contest extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 赛事类型   0-杯赛   1-联赛
     */
    private Integer contestType;

    /**
     * 赛事名称
     */
    private String contestName;

    /**
     * 比赛报名表id
     */
    private Long contestEnrollId;

    /**
     *  参赛类型：  1-全部  2-个人  3-团体
     */
    private Integer entryType;

    /**
     * 团体人数
     */
    private Integer groupNum;

    /**
     * 参赛费用
     */
    private BigDecimal entryFee;

    /**
     * 参赛年龄起始
     */
    private Integer entryBeginAge;

    /**
     * 参赛年龄结束
     */
    private Integer entryOverAge;
    /**
     * 是否启用报名性别筛选条件  0-不启用   1-启用
     */
    private Integer enableSex;
    /**
     * 是否启用报名新生筛选条件  0-不启用   1-启用
     */
    private Integer enableNew;

    /**
     * 报名起始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date entryBeginTime;

    /**
     * 报名终止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date entryOverTime;

    /**
     * 咨询电话
     */
    private String phone;

    /**
     * 咨询邮箱
     */
    private String email;

    /**
     * 0-可上传    1-不可上传
     */
    private Integer isUpload;

    /**
     * 0-单个 1-多个
     */
    private Integer works;

    /**
     * 展示图片
     */
    private String exportUrl;

    /**
     * 比赛内容
     */
    private String contestContent;

    /**
     * 0-不限  1-男 2-女
     */
    private Integer isSex;

    /**
     * 0-不限  1-是新生  2-不是新生
     */
    private Integer isNewStudent;

    /**
     * 如果是联赛下面的杯赛，需要传id     联赛id
     */
    private Long parentId;

    /**
     * 0-待审核  1-通过  2-拒绝
     */
    private Integer examine;

    /**
     * 拒绝理由
     */
    private String result;
    /**
     *  参赛年龄段
     */
    private String ageParticipation;
    /**
     *  报名时间段
     */
    private String registrationTime;
    /**
     *  限制上传 文档  视频  图片 压缩包
     */
    private String workLimit;

    /**
     * 是否收费 0-不收 1-收
     */
    private Integer isFee;

    /**
     * 杯赛下面的关联比赛
     */
    @TableField(exist = false)
    private List<ContestModel> contestModels;

    /**
     * 所属阵地名称
     */
    @TableField(exist = false)
    private String organName;

    /**
     * 报名人数
     */
    @TableField(exist = false)
    private Long bmNum;

    /**
     * 子分类关联赛事
     */
    @TableField(exist = false)
    private List<Contest> zfl;
    /**
     * 0-能  1-不能
     */
    @TableField(exist = false)
    private Integer isJoin;
    /**
     * 0-未收藏  1-已经收藏
     */
    @TableField(exist = false)
    private Integer isSC;

    /**
     * 赛点名
     */
    @TableField(exist = false)
    private String pointName;

    /**
     * 赛点名
     */
    @TableField(exist = false)
    private Long pointId;
    /**
     * 报名人数
     */
    @TableField(exist = false)
    private Long bmrs;

    @TableField(exist = false)
    private String organizationName;
}
