package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 组别下的类别
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_group_category")
public class GroupCategory extends BaseEntity {

    private static final long serialVersionUID = 1L;



    /**
     * 排序 越小越在上面
     */
    private Integer sortId;

    /**
     * 类别名称
     */
    private String categoryName;

    /**
     * 组别的id
     */
    private Long groupId;


}
