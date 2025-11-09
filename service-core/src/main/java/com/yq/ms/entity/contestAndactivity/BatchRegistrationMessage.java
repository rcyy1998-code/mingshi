package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 学生批量报名数据
 * </p>
 *
 * @author shenyuqing
 * @since 2024-08-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_batch_registration_message")
public class BatchRegistrationMessage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 选手姓名
     */
    private String name;

    /**
     * 电话
     */
    private String phone;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 作品类型
     */
    private String workType;

    /**
     * 作品介绍
     */
    private String workContent;

    private String img;

    /**
     * 参赛类型  1-个人  2-团队
     */
    private Integer entryType;

    /**
     * 1-团长  2-团员
     */
    private Integer isLeader;

    /**
     * 队名
     */
    private String teamName;

    private Long batchTeacherId;
    private Long contestId;
    /**
     * 暂存的报名表id
     */
    private Long extendId;
    /**
     * 正式的报名表id
     */
    private Long contestFormId;
    @TableField(exist = false)
    private List<BatchRegistrationMessage> team;

    @TableField(exist = false)
    private  String username;

    @TableField(exist = false)
    private  String mobile;

}
