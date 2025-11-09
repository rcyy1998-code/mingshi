package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * <p>
 * 打分修改记录表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_update_score")
public class UpdateScore extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 修改前分数
     */
    private BigDecimal beforeScore;

    /**
     * 修改后分数
     */
    private BigDecimal afterScore;

    /**
     * 打分表的id
     */
    private Long fractionId;
    /**
     * 修改人
     */
    private Long userId;
    /**
     * 阵地id
     */
    private Long positionId;

    /**
     * 阵地名
     */
    @TableField(exist = false)
    private String positionName;
    /**
     * 评委名
     */
    @TableField(exist = false)
    private String judgeName;
    /**
     * 修改人
     */
    @TableField(exist = false)
    private String userName;
    /**
     * 打分次数
     */
    @TableField(exist = false)
    private Integer times;
}
