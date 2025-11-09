package com.yq.ms.entity.area;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 区域表
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_area_area")
public class AreaArea extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 区域名称
     */
    private String name;

    /**
     * 城市id
     */
    private Long pid;
    @TableField(exist = false)
    private String cityName;
    @TableField(exist = false)
    private String provinceName;

    /**
     * 0=不启用, 1=启用
     */
    private Integer state;

    /**
     * 创建时间
     */
    private Date createTime;


}
