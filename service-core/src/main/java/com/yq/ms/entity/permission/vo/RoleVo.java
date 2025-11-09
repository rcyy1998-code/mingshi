package com.yq.ms.entity.permission.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

import java.util.List;

/**
 * <p>
 * 角色
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Data
public class RoleVo extends PageVo {

    private String name;

    /** 10-总平台超级管理员 */
    private Integer type;

    /**机构id*/
    private Long organizationId;
    /** 权限列表*/
    List<PermissionVo> list;

    private String ids;
}
