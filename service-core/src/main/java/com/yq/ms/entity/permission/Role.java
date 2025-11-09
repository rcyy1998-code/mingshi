package com.yq.ms.entity.permission;

import com.baomidou.mybatisplus.annotation.TableName;
import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 角色
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("t_role")
public class Role extends BaseEntity {

    private String name;

    /**
     * 10-管理员，11-平台用户
     * 20-机构管理员  21-机构用户
     * 30-用户
     * */
    private Integer type;

    /**机构id*/
    private Long organizationId;

    /**
     * 是否允许删除
     * */
    private Integer allowDelete;
}
