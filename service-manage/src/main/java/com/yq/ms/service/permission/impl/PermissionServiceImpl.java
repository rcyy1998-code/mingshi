package com.yq.ms.service.permission.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.permission.Permission;
import com.yq.ms.entity.permission.dto.PermissionDto;
import com.yq.ms.mapper.permission.PermissionMapper;
import com.yq.ms.mapper.permission.RoleMapper;
import com.yq.ms.service.permission.PermissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zh
 * @since 2022-09-21
 */
@Service
@Transactional
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {

    @Resource
    PermissionMapper permissionMapper;
    @Resource
    RoleMapper roleMapper;
    @Override
    public List<PermissionDto> queryAll(Long pId) {
        List<PermissionDto> permissions = permissionMapper.queryAll(pId);
        return permissions;
    }

    @Override
    public List<PermissionDto> queryAllByRoleId(Long pId, Long roleId) {
        List<PermissionDto> permissions = permissionMapper.queryAllByRoleId(pId,roleId);
        return permissions;
    }

    @Override
    public List<PermissionDto> queryAllAndAllot(Long pId, Long roleId) {
        List<PermissionDto> permissions = permissionMapper.queryAllAndAllot(pId,roleId);
        return permissions;
    }
}
