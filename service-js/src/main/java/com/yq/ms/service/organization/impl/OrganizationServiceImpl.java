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
    public void add(Organization organization) {
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("username",organization.getZdzh());
        Long aLong = userMapper.selectCount(queryWrapper);
        if (aLong>0){
            throw new MyException("阵地账号重复");
        }
        QueryWrapper<Organization> organizationQueryWrapper=new QueryWrapper<>();
        organizationQueryWrapper.eq("name",organization.getName());
        organizationQueryWrapper.eq("audit_state",1);
        organizationQueryWrapper.eq("newest",1);
        Long aLong1 = organizationMapper.selectCount(organizationQueryWrapper);
        if (aLong1>0){
            throw new MyException("阵地名称重复");
        }
        AreaArea areaArea = areaAreaMapper.selectById(organization.getRegionId());
        if (areaArea==null){
            throw new MyException("区域不存在");
        }

        organization.setAuditState(0);
        organization.setNewest(0);
        organization.setUniqueId(UniqueUtil.generateNo());
        organizationMapper.insert(organization);
    }

    @Override
    public void update(Organization organization) {

        Organization o = organizationMapper.selectById(organization.getId());

        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("username",organization.getZdzh());
        Long aLong = userMapper.selectCount(queryWrapper);
        if (aLong>0){
            throw new MyException("阵地账号重复");
        }
        QueryWrapper<Organization> organizationQueryWrapper=new QueryWrapper<>();
        organizationQueryWrapper.eq("name",organization.getName());
        organizationQueryWrapper.eq("audit_state",1);
        organizationQueryWrapper.notIn("id",o.getId());
        Long aLong1 = organizationMapper.selectCount(organizationQueryWrapper);
        if (aLong1>0){
            throw new MyException("阵地名称重复");
        }


        if (organization.getPassword()!=null && !organization.getPassword().equals("")){
            User user = userMapper.selectById(o.getUserId());
            String encode = MD5Util.encode(organization.getPassword());
            user.setPassword(encode);
            userMapper.updateById(user);
        }
        if (!o.getZdzh().equals(organization.getZdzh())){
            User user = userMapper.selectById(o.getUserId());
            user.setUsername(o.getZdzh());
            userMapper.updateById(user);
        }
        QueryWrapper<Organization> oq=new QueryWrapper<>();
        oq.eq("unique_id",o.getUniqueId());
        oq.eq("newest",0);
        Organization organization1 = organizationMapper.selectOne(oq);
        if (organization1!=null){
            organizationMapper.sc(organization1.getId());
        }

        organization.setId(null);
        organization.setUniqueId(o.getUniqueId());
        organization.setAuditState(0);
        organization.setNewest(0);
        organizationMapper.insert(organization);

    }

    @Override
    public void delete(Organization organization) {
        organizationMapper.deleteById(organization.getId());
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",organization.getId());
        userMapper.delete(queryWrapper);

    }

    @Override
    public void audit(Organization organization) {
        Organization o = organizationMapper.selectById(organization.getId());
        if (o!=null){

            QueryWrapper<User> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("username",organization.getZdzh());
            Long aLong = userMapper.selectCount(queryWrapper);
            if (aLong>0){
                throw new MyException("阵地账号重复");
            }
            QueryWrapper<Organization> organizationQueryWrapper=new QueryWrapper<>();
            organizationQueryWrapper.eq("name",organization.getName());
            organizationQueryWrapper.eq("audit_state",1);
            organizationQueryWrapper.notIn("id",o.getId());
            Long aLong1 = organizationMapper.selectCount(organizationQueryWrapper);
            if (aLong1>0){
                throw new MyException("阵地名称重复");
            }

            o.setAuditTime(new Date());
            o.setAuditUserId(UserThreadLocal.get().getId());
            o.setAuditState(organization.getAuditState());
            o.setAuditExplain(organization.getAuditExplain());


            if (organization.getAuditState()==1){
                //审核通过
                QueryWrapper<Organization> oq=new QueryWrapper<>();
                oq.eq("unique_id",o.getUniqueId());
                oq.eq("newest",1);
                Organization organization1 = organizationMapper.selectOne(oq);
                if (organization1==null){
                    //创建账号
                    User user=new User();
                    user.setUsername(o.getZdzh());
                    user.setPhone(o.getPrincipalPhone());
                    user.setNickname(o.getPrincipalName());
                    user.setType(20);
                    user.setState(0);
                    user.setOrganizationId(o.getId());
                    user.setPassword(MD5Util.encode(o.getPassword()));
                    userMapper.insert(user);
                    UserRole userRole=new UserRole();
                    userRole.setRoleId(2L);
                    userRole.setUserId(user.getId());
                    userRoleMapper.insert(userRole);

                    o.setNewest(1);
                    o.setUserId(user.getId());
                    o.setPassword("");
                    organizationMapper.updateById(o);
                }else {

                    organizationMapper.sc(o.getId());

                    o.setId(organization1.getId());
                    o.setCreateTime(organization1.getCreateTime());
                    o.setNewest(1);
                    o.setPassword("");
                    organizationMapper.updateById(o);

                }
            }else {

                organizationMapper.updateById(o);
            }
        }
    }

    @Override
    public IPage<Organization> page(OrganizationVo vo) {
        IPage<Organization> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<Organization> queryWrapper=new QueryWrapper<>();
        if (vo.getState()!=null && vo.getState()==1){
            queryWrapper.eq("audit_state",1);
            queryWrapper.eq("newest",1);
        }
        if (vo.getState()!=null && vo.getState()==0){
            queryWrapper.eq("audit_state",0);
            queryWrapper.eq("newest",0);
        }
        if (vo.getZdzh()!=null && !vo.getZdzh().equals("")){
            queryWrapper.like("zdzh",vo.getZdzh());
        }
        if (vo.getName()!=null && !vo.getName().equals("")){
            queryWrapper.like("name",vo.getName());
        }

        queryWrapper.orderByDesc("id");
        organizationMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
