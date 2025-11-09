package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import com.yq.ms.entity.teacher.TeacherTeamMember;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityMapper;
import com.yq.ms.mapper.teacher.TeacherTeamMemberMapper;
import com.yq.ms.service.teacher.TeacherInformationService;
import com.yq.ms.vo.TeacherInformationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 老师信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherInformationServiceImpl extends ServiceImpl<TeacherInformationMapper, TeacherInformation> implements TeacherInformationService {

    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    TeacherJwSpecialityMapper teacherJwSpecialityMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    TeacherTeamMemberMapper teacherTeamMemberMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;

    @Override
    public IPage<TeacherInformation> page(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        vo.setZcxgs(1);
        teacherInformationMapper.jslb(iPage,vo);
        return iPage;
    }

    @Override
    public TeacherInformation get(Long id) {
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(id);
        QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",id);
        List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
        for (int i = 0; i < teacherJwSpecialities.size(); i++) {
            JwSpeciality dl = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityDlId());
            if (dl!=null){
                teacherJwSpecialities.get(i).setJwSpecialityDlName(dl.getName());
            }
            JwSpeciality zy = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityZyId());
            if (zy!=null){
                teacherJwSpecialities.get(i).setJwSpecialityZyName(zy.getName());
            }
        }
        teacherInformation.setList(teacherJwSpecialities);
        return teacherInformation;
    }

    @Override
    public List<TeacherInformation> kcjslb(TeacherInformation teacherInformation) {
        List<TeacherInformation> list=new ArrayList<>();
        JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(teacherInformation.getId());
//        JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(teacherInformation.getId());
        Long courseId = jwSemesterClassroomCourse.getCourseId();
        Long semesterId = jwSemesterClassroomCourse.getSemesterId();
        Long organizationId = jwSemesterClassroomCourse.getOrganizationId();
        JwCourse course = jwCourseMapper.selectById(courseId);
        List<TeacherInformation> cxkcjs = jwSemesterCourseTimetableMapper.cxkcjs(semesterId, organizationId, courseId);

        for (int i = 0; i < cxkcjs.size(); i++) {
            TeacherInformation teacher = cxkcjs.get(i);
            QueryWrapper<TeacherTeamMember> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("js_id",teacher.getId());
            queryWrapper.eq("jw_speciality_dl_id",course.getDlId());
            queryWrapper.eq("jw_speciality_zy_id",course.getZyId());
            queryWrapper.eq("ms_audit_state",1);
            queryWrapper.eq("pt_audit_state",1);
            queryWrapper.eq("audit_state",1);
            List<TeacherTeamMember> teacherTeamMembers = teacherTeamMemberMapper.selectList(queryWrapper);
            for (int j = 0; j < teacherTeamMembers.size(); j++) {
                TeacherInformation teacherInformation1 = teacherInformationMapper.selectById(teacherTeamMembers.get(j).getMsId());
                list.add(teacherInformation1);
            }
        }
        list.addAll(cxkcjs);
        return list;
    }


    @Override
    public void update(TeacherInformation teacherInformation) {
        QueryWrapper<TeacherInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("id_card",teacherInformation.getIdCard());
        queryWrapper1.eq("type",teacherInformation.getType());
//        queryWrapper1.eq("newest",1);
        queryWrapper1.eq("audit_state",1);
        queryWrapper1.eq("state",0);
        queryWrapper1.notIn("id",teacherInformation.getId());

        Long aLong1 = teacherInformationMapper.selectCount(queryWrapper1);
        if (aLong1>0){
            throw new MyException("身份证号重复");
        }

        QueryWrapper<TeacherInformation> queryWrapper2=new QueryWrapper<>();
        queryWrapper2.eq("phone",teacherInformation.getPhone());
        queryWrapper2.eq("type",teacherInformation.getType());
//        queryWrapper2.eq("newest",1);
        queryWrapper2.eq("audit_state",1);
        queryWrapper2.eq("state",0);
        queryWrapper2.notIn("id",teacherInformation.getId());
        Long aLong2 = teacherInformationMapper.selectCount(queryWrapper2);
        if (aLong2>0){
            throw new MyException("手机号重复");
        }
        TeacherInformation teacher = teacherInformationMapper.selectById(teacherInformation.getId());

        QueryWrapper<TeacherInformation> oq=new QueryWrapper<>();
        oq.eq("unique_id",teacher.getUniqueId());
        oq.eq("newest",0);
        TeacherInformation teacherInformation1 = teacherInformationMapper.selectOne(oq);
        if (teacherInformation1!=null){
            teacherInformationMapper.sc(teacherInformation1.getId());
            teacherJwSpecialityMapper.sc(teacherInformation1.getId());
        }
        teacherInformation.setId(null);
        teacherInformation.setUniqueId(teacher.getUniqueId());
        teacherInformation.setAuditState(0);
        teacherInformation.setNewest(0);
        teacherInformation.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        teacherInformationMapper.insert(teacherInformation);


        List<TeacherJwSpeciality> list = teacherInformation.getList();
        if (list!=null){
            for (int i = 0; i < list.size(); i++) {
                TeacherJwSpeciality teacherJwSpeciality = list.get(i);
                teacherJwSpeciality.setId(null);
                teacherJwSpeciality.setTeacherId(teacherInformation.getId());
                teacherJwSpecialityMapper.insert(teacherJwSpeciality);
            }
        }

    }
}
