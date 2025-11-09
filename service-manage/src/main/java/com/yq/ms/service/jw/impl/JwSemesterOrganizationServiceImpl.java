package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.jw.JwSemesterOrganizationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期信息-关联机构 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
@Service
@Transactional
public class JwSemesterOrganizationServiceImpl extends ServiceImpl<JwSemesterOrganizationMapper, JwSemesterOrganization> implements JwSemesterOrganizationService {

    @Resource
    JwSemesterOrganizationMapper jwSemesterOrganizationMapper;
    @Resource
    JwSemesterMapper jwSemesterMapper;
    @Resource
    JwSemesterClassroomMapper jwSemesterClassroomMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Override
    public void add(JwSemester jwSemester) {

        QueryWrapper<JwSemesterOrganization> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("semester_id",jwSemester.getSemesterId());
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper2);
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            jwSemesterOrganizationMapper.deleteById(jwSemesterOrganizations.get(i).getId());
        }
        for (int j = 0; j < jwSemester.getList().size(); j++) {
            JwSemesterOrganization jwSemesterOrganization = jwSemester.getList().get(j);
            QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("semester_id",jwSemester.getSemesterId());
            queryWrapper.eq("organization_id",jwSemesterOrganization.getOrganizationId());
            boolean exists = jwSemesterOrganizationMapper.exists(queryWrapper);
            if (exists){
                continue;
            }
            JwSemester semester = jwSemesterMapper.selectById(jwSemester.getSemesterId());
            jwSemesterOrganization.setName(semester.getName());
            jwSemesterOrganization.setSemesterId(jwSemester.getSemesterId());
            jwSemesterOrganizationMapper.insert(jwSemesterOrganization);

            for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
                if (jwSemesterOrganizations.get(i).getId().compareTo(jwSemesterOrganization.getOrganizationId())==0){
                    jwSemesterOrganizations.remove(i);
                    break;
                }
            }
        }
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterOrganization organization = jwSemesterOrganizations.get(i);

            QueryWrapper<JwSemesterClassroom> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("semester_id",jwSemester.getSemesterId());
            queryWrapper.eq("organization_id",organization.getOrganizationId());
            jwSemesterClassroomMapper.delete(queryWrapper);

            QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",jwSemester.getSemesterId());
            queryWrapper1.eq("organization_id",organization.getOrganizationId());
            jwSemesterClassroomCourseMapper.delete(queryWrapper1);
        }


    }

    @Override
    public void updateName(JwSemesterOrganization jwSemesterOrganization) {
        JwSemesterOrganization jwSemesterOrganization1 = jwSemesterOrganizationMapper.selectById(jwSemesterOrganization.getId());
        jwSemesterOrganization1.setName(jwSemesterOrganization.getName());
        jwSemesterOrganizationMapper.updateById(jwSemesterOrganization1);
    }

    @Override
    public void delete(JwSemesterOrganization jwSemesterOrganization) {
        JwSemesterOrganization organization = jwSemesterOrganizationMapper.selectById(jwSemesterOrganization.getId());
        jwSemesterOrganizationMapper.deleteById(jwSemesterOrganization.getId());

        QueryWrapper<JwSemesterClassroom> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",organization.getSemesterId());
        queryWrapper.eq("organization_id",organization.getOrganizationId());
        jwSemesterClassroomMapper.delete(queryWrapper);

        QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("semester_id",organization.getSemesterId());
        queryWrapper1.eq("organization_id",organization.getOrganizationId());
        jwSemesterClassroomCourseMapper.delete(queryWrapper1);
    }

    @Override
    public List<JwSemesterOrganization> all(JwSemesterOrganization jwSemesterOrganization) {

        QueryWrapper<JwSemesterOrganization> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterOrganization.getSemesterId());
        List<JwSemesterOrganization> jwSemesterOrganizations = jwSemesterOrganizationMapper.selectList(queryWrapper);
        for (int i = 0; i < jwSemesterOrganizations.size(); i++) {
            JwSemesterOrganization organization = jwSemesterOrganizations.get(i);
            Organization organization1 = organizationMapper.selectById(organization.getOrganizationId());
            jwSemesterOrganizations.get(i).setOrganizationName(organization1.getName());
            QueryWrapper<JwSemesterClassroom> queryWrapper1=new QueryWrapper<>();
            queryWrapper1.eq("semester_id",organization.getSemesterId());
            queryWrapper1.eq("organization_id",organization.getOrganizationId());
            List<JwSemesterClassroom> jwSemesterClassrooms = jwSemesterClassroomMapper.selectList(queryWrapper1);
            for (int j = 0; j < jwSemesterClassrooms.size(); j++) {
                JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassrooms.get(j).getClassroomId());
                jwSemesterClassrooms.get(j).setClassroomName(jwClassroom.getName());
            }
            jwSemesterOrganizations.get(i).setList(jwSemesterClassrooms);
        }
        return jwSemesterOrganizations;
    }
}
