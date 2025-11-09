package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 赛事结果表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_contest_result")
public class ContestResult extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 报名ID
     */
    private Long contestFormId;

    /**
     * 赛点ID
     */
    private Long contestExtendId;

    /**
     * 名次
     */
    private String ranking;

    /**
     * 1晋级，-1淘汰
     */
    private Integer state;

    /**
     * 详情
     */
    private String detail;
    /**
     * 总分
     */
    private BigDecimal totalScore;
    /**
     *   1-需要弹窗  2-已经弹窗
     */
    private Integer notification;

    /**
     * 赛事id
     */
    private Long contestId;
    /***
     * 1-缴费或者作品上传已完成
     */
    private Integer isFinish;
    /**
     * 1-完成
     */
    private Integer contestOver;
}
