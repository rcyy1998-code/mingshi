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
 * 消息表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_message")
public class Message extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 1-杯赛  2-联赛
     */
    private Integer contestType;

    /**
     * 赛事id
     */
    private Long contestId;
    @TableField(exist = false)
    private String contestName;
    /**
     * 赛点id
     */
    private Long contestExtendId;
    @TableField(exist = false)
    private String pointName;
    /**
     * 消息内容
     */
    private String content;

    /**
     * 阵地id
     */
    private  Long  positionId;
}
