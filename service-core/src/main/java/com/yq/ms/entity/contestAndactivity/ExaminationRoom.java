package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import com.yq.ms.entity.permission.User;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 分组（考场）
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_examination_room")
public class ExaminationRoom extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 考场名
     */
    private String roomName;

    /**
     * 赛点id
     */
    private Long contestExtendId;
    /**
     * 设置的赛点的评分id
     */
    private Long judgesSetId;
    /**
     *  评委id  可多人
     */
    private String judgeId;

    /**
     *  参赛类型：  1-个人 2-团体
     */
    private Integer entryType;

    /**
     * 评委的id
     */
    @TableField(exist = false)
    private List<Long> ids;
    /**
     * 评委信息
     */
    @TableField(exist = false)
    private List<User> users;
}
