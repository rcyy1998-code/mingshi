package com.yq.ms.entity.permission.dto;

import com.yq.ms.entity.common.BaseEntity;
import lombok.Data;

/**
 * <p>
 * 角色
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Data
public class RoleDto extends BaseEntity {

    private String name;

    /** 10-总平台超级管理员,20-机构超级管理员,30-用户 */
    private Integer type;

    /**公司id*/
    private Long companyId;

    private Integer number;
}
