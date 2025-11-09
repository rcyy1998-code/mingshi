package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 用户的收藏
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_user_collect")
public class UserCollect extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 其他关联id
     */
    private Long otherId;

    /**
     * 类型：0-赛事动态   1-赛事成果  2-活动  4-商品   5-教师
     */
    private Integer type;

    /**
     * 0-取消收藏  1-收藏
     */
    @TableField(exist = false)
    private Integer isCollect;
}
