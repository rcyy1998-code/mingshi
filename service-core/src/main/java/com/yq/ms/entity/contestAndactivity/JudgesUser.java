package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 考场关联评委
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_judges_user")
public class JudgesUser extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 考场id
     */
    private Long roomId;

    /**
     * 报名表id
     */
    private Long contestFormId;
    /**
     * 赛点id
     */
    private Long contestExtendId;

    /**
     *  参赛类型：  1-个人   2-团体
     */
    private Integer entryType;
}
