package com.yq.ms.service.organization.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.area.AreaCity;
import com.yq.ms.entity.area.AreaProvince;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.permission.UserRole;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.area.AreaCityMapper;
import com.yq.ms.mapper.area.AreaProvinceMapper;
import com.yq.ms.mapper.contestAndactivity.ActivityMapper;
import com.yq.ms.mapper.contestAndactivity.ContestMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.mapper.permission.UserRoleMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.organization.OrganizationService;
import com.yq.ms.utils.MD5Util;
import com.yq.ms.utils.UniqueUtil;
import com.yq.ms.vo.OrganizationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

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
    @Resource
    AreaCityMapper areaCityMapper;
    @Resource
    AreaProvinceMapper areaProvinceMapper;
    @Resource
    ActivityMapper activityMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;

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
        organization.setNewest(1);
        organization.setUniqueId(UniqueUtil.generateNo());
        organizationMapper.insert(organization);
    }

    @Override
    public void update(Organization organization) {

        Organization o = organizationMapper.selectById(organization.getId());

        QueryWrapper<Organization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("zdzh",organization.getZdzh());
        queryWrapper.eq("audit_state",1);
        queryWrapper.notIn("id",organization.getId());
        Long aLong = organizationMapper.selectCount(queryWrapper);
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
        Organization organization1 = organizationMapper.selectById(organization.getId());
        QueryWrapper<User> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",organization.getId());
        userMapper.delete(queryWrapper);

        QueryWrapper<Organization> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("unique_id",organization1.getUniqueId());
        organizationMapper.delete(queryWrapper1);

    }

    @Override
    public void audit(Organization organization) {

        Organization o = organizationMapper.selectById(organization.getId());
        if (o!=null){

            QueryWrapper<Organization> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("zdzh",o.getZdzh());
            queryWrapper.eq("audit_state",1);
            queryWrapper.notIn("unique_id",o.getUniqueId());
            Long aLong = organizationMapper.selectCount(queryWrapper);
            if (aLong>0){
                throw new MyException("阵地账号重复");
            }
            QueryWrapper<Organization> organizationQueryWrapper=new QueryWrapper<>();
            organizationQueryWrapper.eq("name",organization.getName());
            organizationQueryWrapper.eq("audit_state",1);
            organizationQueryWrapper.notIn("unique_id",o.getUniqueId());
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
                oq.eq("audit_state",1);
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
        Long organizationId = UserThreadLocal.get().getOrganizationId();
        IPage<Organization> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<Organization> queryWrapper=new QueryWrapper<>();
        if (vo.getState()!=null && vo.getState()==1){
            queryWrapper.in("audit_state",1,2);
            queryWrapper.eq("newest",1);
        }
        if (vo.getState()!=null && vo.getState()==0){
            queryWrapper.eq("audit_state",0);
        }
        if (vo.getAuditState()!=null){
            queryWrapper.eq("audit_state",vo.getAuditState());
        }
        if (vo.getZdzh()!=null && !vo.getZdzh().equals("")){
            queryWrapper.like("zdzh",vo.getZdzh());
        }
        if (vo.getName()!=null && !vo.getName().equals("")){
            queryWrapper.like("name",vo.getName());
        }
        if (organizationId!=null && organizationId==-1){
//            queryWrapper.eq("parent_id",organizationId);
        }else {
            queryWrapper.and(wrapper -> wrapper.eq("parent_id",organizationId) .or().eq("id", organizationId));
        }
        if (vo.getRegionId()!=null ){
            queryWrapper.eq("region_id",vo.getRegionId());
        }
        queryWrapper.orderByDesc("create_time");
        organizationMapper.selectPage(iPage,queryWrapper);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Long regionId = iPage.getRecords().get(i).getRegionId();
            Long uniqueId = iPage.getRecords().get(i).getUniqueId();
            Long parentId = iPage.getRecords().get(i).getParentId();

            Long ss = contestMapper.selectCount(new QueryWrapper<Contest>()
                    .eq("create_user_id", iPage.getRecords().get(i).getId())
                            .eq("examine",1)
                            .isNull("parent_id")
                    );
//            List<Contest> contests = contestMapper.selectList(new QueryWrapper<Contest>()
//                    .eq("create_user_id", vo.getId())
//                    .eq("examine", 1)
//                    .isNull("parent_id"));
//            iPage.getRecords().get(i).setSsSum((long)contests.size());
            iPage.getRecords().get(i).setSsSum(ss);
            Long hd = activityMapper.selectCount(new QueryWrapper<Activity>()
                    .eq("position_id", iPage.getRecords().get(i).getId()));
            iPage.getRecords().get(i).setHdSum(hd);
            Long kc = jwCourseMapper.selectCount(new QueryWrapper<JwCourse>()
                    .eq("organization_id", iPage.getRecords().get(i).getId()));
            iPage.getRecords().get(i).setKcSum(kc);
            Long ms = teacherInformationMapper.selectCount(new QueryWrapper<TeacherInformation>()
                    .eq("organization_id", iPage.getRecords().get(i).getId()).eq("newest",1)
                    .eq("type",3));
            iPage.getRecords().get(i).setMsSum(ms);
            Long js = teacherInformationMapper.selectCount(new QueryWrapper<TeacherInformation>()
                    .eq("organization_id", iPage.getRecords().get(i).getId()).eq("newest",1)
                    .eq("type",1));
            iPage.getRecords().get(i).setJsSum(js);

            AreaArea areaArea = areaAreaMapper.selectById(regionId);
            if (areaArea==null){
                continue;
            }
            iPage.getRecords().get(i).setRegionName(areaArea.getName());
            AreaCity areaCity = areaCityMapper.selectById(areaArea.getPid());
            if (areaCity==null){
                continue;
            }
            iPage.getRecords().get(i).setSzsqName(areaCity.getName());
            iPage.getRecords().get(i).setSzsqId(areaCity.getId());
            AreaProvince areaProvince = areaProvinceMapper.selectById(areaCity.getPid());
            if (areaProvince==null){
                continue;
            }

            iPage.getRecords().get(i).setSzsfName(areaProvince.getName());
            iPage.getRecords().get(i).setSzsfId(areaProvince.getId());

            QueryWrapper<Organization> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("unique_id",uniqueId);
            queryWrapper1.eq("newest",0);
            Organization organization = organizationMapper.selectOne(queryWrapper1);
            if (organization!=null){
                iPage.getRecords().get(i).setShId(organization.getId());
                iPage.getRecords().get(i).setAuditState(organization.getAuditState());
                iPage.getRecords().get(i).setAuditExplain(organization.getAuditExplain());
                iPage.getRecords().get(i).setAuditTime(organization.getAuditTime());
            }

            Organization organization2 = organizationMapper.selectById(parentId);
            if (organization2!=null){
                iPage.getRecords().get(i).setParentName(organization2.getName());
            }

        }
        return iPage;
    }

    @Override
    public List<Organization> cxzxq() {
        QueryWrapper<Organization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("audit_state",1);
        queryWrapper.eq("newest",1);
        queryWrapper.isNull("parent_id");
        List<Organization> organizations = organizationMapper.selectList(queryWrapper);
        return organizations;
    }
}
