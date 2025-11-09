package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourseKcdg;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.jw.JwSemesterClassroomCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseKcdgMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.jw.JwSemesterCourseKcdgService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-课程大纲 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-09-05
 */
@Service
@Transactional
public class JwSemesterCourseKcdgServiceImpl extends ServiceImpl<JwSemesterCourseKcdgMapper, JwSemesterCourseKcdg> implements JwSemesterCourseKcdgService {

    @Resource
    JwSemesterCourseKcdgMapper jwSemesterCourseKcdgMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Override
    public JwSemesterCourseKcdg get(JwSemesterCourseKcdg jwSemesterCourseKcdg) {
        JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourseMapper.selectById(jwSemesterCourseKcdg.getId());
        QueryWrapper<JwSemesterCourseKcdg> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterClassroomCourse.getSemesterId());
        queryWrapper.eq("organization_id",jwSemesterClassroomCourse.getOrganizationId());
        queryWrapper.eq("course_id",jwSemesterClassroomCourse.getCourseId());
        JwSemesterCourseKcdg jwSemesterCourseKcdg1 = jwSemesterCourseKcdgMapper.selectOne(queryWrapper);
        if (jwSemesterCourseKcdg1!=null){
            TeacherInformation teacherInformation = teacherInformationMapper.selectById(jwSemesterCourseKcdg1.getTeacherId());
            jwSemesterCourseKcdg1.setTeacherName(teacherInformation.getName());
        }
        return jwSemesterCourseKcdg1;
    }
}
