package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 比赛报名团队表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_contest_form_team")
public class ContestFormTeam extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * 赛事ID
     */
    private Long contestId;

    /**
     * 报名表ID
     */
    private Long contestFormId;

    /**
     * 团队id
     */
    private Long teamId;
    /**
     * 是否为团长 1-是  2-不是
     */
    private Integer isLeader;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 学员名字
     */
    private String username;

    /**
     * 学员手机号
     */
    private String mobile;

    /**
     * 生日
     */
    private String birthday;
    /**
     * 身份证
     */
    private String idCard;
    /**
     * 登记照
     */
    private String img;
    /**
     * 0未填写资料，1已填写资料
     */
    private Integer state;

    /**
     * 0没作废，1作废
     */
    private Integer hasCancel;
    /**
     * 限制人数
     */
    private Integer limitNum;

    private String sex;
}
