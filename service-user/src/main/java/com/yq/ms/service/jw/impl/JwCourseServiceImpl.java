package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.jw.JwCourseService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwCourseVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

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
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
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

        //报名人数
        QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_Id",jwSemesterClassroomCourse.getSemesterId());
        queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
        queryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
        queryWrapper.eq("state",1);
        queryWrapper.isNull("tkzt");
        Long aLong = jwSemesterCourseUserMapper.selectCount(queryWrapper);
        course.setBmrs(aLong);

        QueryWrapper<JwSemesterCourseTimetable> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
        queryWrapper1.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
        queryWrapper1.eq("classroom_id",jwSemesterClassroomCourse.getClassroomId());
        queryWrapper1.gt("rq", new Date());
        List<JwSemesterCourseTimetable> jwSemesterCourseTimetables = jwSemesterCourseTimetableMapper.selectList(queryWrapper1);
        for (int i = 0; i < jwSemesterCourseTimetables.size(); i++) {
            JwSemesterCourseTimetable timetable = jwSemesterCourseTimetables.get(i);
            course.setXckksj(DateTimeUtil.getStrDateTime3(timetable.getRq())+" "
                    +DateTimeUtil.getStrDateTime5(timetable.getSkkssj())+"-"+DateTimeUtil.getStrDateTime5(timetable.getSkjssj()));
            break;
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
