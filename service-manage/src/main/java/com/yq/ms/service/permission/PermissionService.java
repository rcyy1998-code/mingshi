package com.yq.ms.service.permission;

import com.yq.ms.entity.permission.Permission;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.permission.dto.PermissionDto;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
public interface PermissionService extends IService<Permission> {

    /** 查询所有的权限 */
    List<PermissionDto> queryAll(@Param("pId") Long pId);
    /** 根据角色查询已分配的所有的权限 */
    List<PermissionDto> queryAllByRoleId(@Param("pId") Long pId,@Param("roleId") Long roleId);
    /** 查询所有的权限,与分配情况 */
    List<PermissionDto> queryAllAndAllot(@Param("pId") Long pId,@Param("roleId") Long roleId);
}
