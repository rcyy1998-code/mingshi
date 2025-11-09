package com.yq.ms.entity.area;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 省份表
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_area_province")
public class AreaProvince extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 省份名称
     */
    private String name;

    /**
     * 0=不启用, 1=启用
     */
    private Integer state;

    /**
     * 创建时间
     */
    private Date createTime;


}
