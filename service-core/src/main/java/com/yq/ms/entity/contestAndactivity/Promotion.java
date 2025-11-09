package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 晋级表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_promotion")
public class Promotion extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 1-晋级  2-淘汰
     */
    private Integer state;

    /**
     * 名次
     */
    private String ranking;

    /**
     * 报名id
     */
    private Long formId;

    /**
     * 详情
     */
    private String detail;


}
