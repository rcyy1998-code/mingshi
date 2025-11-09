package com.yq.ms.entity.contestAndactivity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 字典数据表
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_sys_dic_data")
public class SysDicData extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 字典值id
     */
    private Long dicId;

    /**
     * 排序，越小越在前面
     */
    private Integer sortNum;

    /**
     * 字典数据名字
     */
    private String dicDataName;

    @TableField(exist = false)
    private Integer isSelect;
}
