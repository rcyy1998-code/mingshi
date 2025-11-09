package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.jw.JwCourseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-课程信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
@Service
@Transactional
public class JwCourseServiceImpl extends ServiceImpl<JwCourseMapper, JwCourse> implements JwCourseService {

    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    JwSemesterMapper jwSemesterMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Override
    public JwCourse get(Long id) {
//        JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(id);
        JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(id);
        Long semesterId = jwSemesterClassroomCourse.getSemesterId();
        JwSemester jwSemester = jwSemesterMapper.selectById(semesterId);
        Long organizationId = jwSemesterClassroomCourse.getOrganizationId();
        Organization organization = organizationMapper.selectById(organizationId);
        JwCourse course = jwCourseMapper.get(jwSemesterClassroomCourse.getCourseId());
        JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassroomCourse.getClassroomId());
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(jwSemesterClassroomCourse.getTeacherId());
        if (organization!=null){
            course.setOrganizationName(organization.getName());
            course.setOrganizationAddress(organization.getAddress());
        }
        if (jwSemester!=null){
            course.setBmksrq(jwSemester.getBmksrq());
            course.setBmjsrq(jwSemester.getBmjsrq());
            course.setSemesterName(jwSemester.getName());
        }
        if (jwClassroom!=null){
            course.setClassroomName(jwClassroom.getName());
        }
        if (teacherInformation!=null){
            course.setTeacherName(teacherInformation.getName());
        }
        return course;
    }

    @Override
    public JwCourse byTimetableId(Long id) {
        JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(id);
        Long semesterId = timetable.getSemesterId();
        JwSemester jwSemester = jwSemesterMapper.selectById(semesterId);
        Long organizationId = timetable.getOrganizationId();
        Organization organization = organizationMapper.selectById(organizationId);
        JwCourse course = jwCourseMapper.get(timetable.getCourseId());
        JwClassroom jwClassroom = jwClassroomMapper.selectById(timetable.getClassroomId());
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(timetable.getTeacherId());
        if (organization!=null){
            course.setOrganizationName(organization.getName());
            course.setOrganizationAddress(organization.getAddress());
        }
        if (jwSemester!=null){
            course.setBmksrq(jwSemester.getBmksrq());
            course.setBmjsrq(jwSemester.getBmjsrq());
            course.setSemesterName(jwSemester.getName());
        }
        if (jwClassroom!=null){
            course.setClassroomName(jwClassroom.getName());
        }
        if (teacherInformation!=null){
            course.setTeacherName(teacherInformation.getName());
        }
        course.setDqkc(timetable.getDqkc());
        course.setRq(timetable.getRq());
        course.setSkkssj(timetable.getSkkssj());
        course.setSkjssj(timetable.getSkjssj());
        QueryWrapper<JwSemesterCourse> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",timetable.getSemesterId());
        queryWrapper.eq("organization_id",timetable.getOrganizationId());
        queryWrapper.eq("course_id",timetable.getCourseId());
        JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectOne(queryWrapper);
        if (jwSemesterCourse!=null){
            course.setZkc(jwSemesterCourse.getZkc());
        }
        return course;
    }


    @Override
    public JwCourse byJsctId(Long id) {
//        JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(id);
        JwSemesterCourseTimetable jwSemesterClassroomCourse = jwSemesterCourseTimetableMapper.selectById(id);
        Long semesterId = jwSemesterClassroomCourse.getSemesterId();
        JwSemester jwSemester = jwSemesterMapper.selectById(semesterId);
        Long organizationId = jwSemesterClassroomCourse.getOrganizationId();
        Organization organization = organizationMapper.selectById(organizationId);
        JwCourse course = jwCourseMapper.get(jwSemesterClassroomCourse.getCourseId());
        JwClassroom jwClassroom = jwClassroomMapper.selectById(jwSemesterClassroomCourse.getClassroomId());
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(jwSemesterClassroomCourse.getTeacherId());
        if (organization!=null){
            course.setOrganizationName(organization.getName());
            course.setOrganizationAddress(organization.getAddress());
        }
        if (jwSemester!=null){
            course.setBmksrq(jwSemester.getBmksrq());
            course.setBmjsrq(jwSemester.getBmjsrq());
            course.setSemesterName(jwSemester.getName());
        }
        if (jwClassroom!=null){
            course.setClassroomName(jwClassroom.getName());
        }
        if (teacherInformation!=null){
            course.setTeacherName(teacherInformation.getName());
        }

        //报名人数
        QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semesterId",jwSemesterClassroomCourse.getSemesterId());
        queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
        queryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
        return course;
    }

}
