package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 赛区表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_zone")
public class Zone  extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 赛区名
     */
    private String zoneName;

    /**
     * 赛事id
     */
    private Long contestId;


}
