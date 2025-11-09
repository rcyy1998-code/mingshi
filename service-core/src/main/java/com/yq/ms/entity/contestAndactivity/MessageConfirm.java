package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 用户确认表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_message_confirm")
public class MessageConfirm extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     * 赛事id
     */
    private Long contestId;

    /**
     * 确认用户
     */
    private String username;

    /**
     * 确认用户电话
     */
    private String phone;
    /**
     * 赛事名
     */
    private String conteName;

    @TableField(exist = false)
    private String content;
private Long  contestFormId;

private Integer isConfirm;
}
