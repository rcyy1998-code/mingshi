package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 转发点赞
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_dynamic_zhuanfa_message")
public class DynamicZhuanfaMessage extends BaseEntity  {

    private static final long serialVersionUID = 1L;

    /**
     * 动态
     */
    private Long dynamicId;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 操作类型  1-转发  2-点赞  3-收藏
     */
    private Integer type;

    /**
     * 1-点赞 2-取消点赞
     */
    @TableField(exist = false)
    private Integer isDZ;
}
