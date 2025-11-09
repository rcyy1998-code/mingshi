package com.yq.ms.service.organization.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.UserRole;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.permission.UserRoleMapper;
import com.yq.ms.service.organization.OrganizationService;
import com.yq.ms.utils.MD5Util;
import com.yq.ms.utils.UniqueUtil;
import com.yq.ms.vo.OrganizationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;

/**
 * <p>
 * 组织/机构表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class OrganizationServiceImpl extends ServiceImpl<OrganizationMapper, Organization> implements OrganizationService {

    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    UserMapper userMapper;
    @Resource
    AreaAreaMapper areaAreaMapper;
    @Resource
    UserRoleMapper userRoleMapper;

    @Override
    public IPage<Organization> page(OrganizationVo vo) {
        IPage<Organization> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<Organization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("audit_state",1);
        queryWrapper.eq("newest",1);

        if (vo.getName()!=null && !vo.getName().equals("")){
            queryWrapper.like("name",vo.getName());
        }

        organizationMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
