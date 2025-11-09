package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 评委打分公式
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_mathes")
public class Mathes extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 公式名
     */
    private String formula;

    /**
     * 计算公式内容
     */
    private String formulaContent;


}
