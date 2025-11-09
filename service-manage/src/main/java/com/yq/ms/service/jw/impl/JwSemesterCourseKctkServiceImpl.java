package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.jw.*;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.service.jw.JwSemesterCourseKctkService;
import com.yq.ms.vo.JwSemesterCourseKctkVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-课程退课 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Service
@Transactional
public class JwSemesterCourseKctkServiceImpl extends ServiceImpl<JwSemesterCourseKctkMapper, JwSemesterCourseKctk> implements JwSemesterCourseKctkService {

    @Resource
    JwSemesterCourseKctkMapper jwSemesterCourseKctkMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwSemesterClassroomCourseMapper jwSemesterClassroomCourseMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwSemesterCourseKctkXqMapper jwSemesterCourseKctkXqMapper;

    @Override
    public void kctk(JwSemesterCourse jwSemesterCourse) {

        QueryWrapper<JwSemesterCourseUser> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("semester_id",jwSemesterCourse.getSemesterId());
        queryWrapper.eq("organization_id",jwSemesterCourse.getOrganizationId());
        queryWrapper.eq("course_id",jwSemesterCourse.getCourseId());
        List<JwSemesterCourseUser> jwSemesterCourseUsers = jwSemesterCourseUserMapper.selectList(queryWrapper);

        QueryWrapper<JwSemesterClassroomCourse> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("semester_id",jwSemesterCourse.getSemesterId());
        queryWrapper1.eq("organization_id",jwSemesterCourse.getOrganizationId());
        queryWrapper1.eq("course_id",jwSemesterCourse.getCourseId());
        List<JwSemesterClassroomCourse> jwSemesterClassroomCourses = jwSemesterClassroomCourseMapper.selectList(queryWrapper1);
        if (jwSemesterClassroomCourses.size()==0){
            return;
        }
        Long teacherId = jwSemesterClassroomCourses.get(0).getTeacherId();
        JwCourse course = jwCourseMapper.selectById(jwSemesterCourse.getCourseId());



        JwSemesterCourseKctk jwSemesterCourseKctk=new JwSemesterCourseKctk();
        jwSemesterCourseKctk.setSemesterId(jwSemesterCourse.getSemesterId());
        jwSemesterCourseKctk.setOrganizationId(jwSemesterCourse.getOrganizationId());
        jwSemesterCourseKctk.setCourseId(jwSemesterCourse.getCourseId());
        jwSemesterCourseKctk.setTeacherId(teacherId);
        jwSemesterCourseKctk.setBmrs(jwSemesterCourseUsers.size());
        jwSemesterCourseKctkMapper.insert(jwSemesterCourseKctk);

        for (int i = 0; i < jwSemesterClassroomCourses.size(); i++) {
            JwSemesterClassroomCourse jwSemesterClassroomCourse = jwSemesterClassroomCourses.get(i);
//            jwSemesterClassroomCourse.setId(null);
//            jwSemesterClassroomCourse.setTeacherId(null);
//            jwSemesterClassroomCourseMapper.insert(jwSemesterClassroomCourse);
            jwSemesterClassroomCourseMapper.zwk(jwSemesterClassroomCourse.getId());
        }
        for (int i = 0; i < jwSemesterCourseUsers.size(); i++) {
            JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUsers.get(i);

            JwSemesterCourseKctkXq jwSemesterCourseKctkXq=new JwSemesterCourseKctkXq();
            jwSemesterCourseKctkXq.setKctkId(jwSemesterCourseKctk.getId());
            jwSemesterCourseKctkXq.setZqbmxxId(jwSemesterCourseUser.getId());
            jwSemesterCourseKctkXq.setYkcfy(course.getFy());
            jwSemesterCourseKctkXq.setYjkcfy(new BigDecimal(0));
            jwSemesterCourseKctkXq.setJe(new BigDecimal(0));
            jwSemesterCourseKctkXq.setUserId(jwSemesterCourseUser.getUserId());
            jwSemesterCourseKctkXq.setStudentId(jwSemesterCourseUser.getStudentId());
            jwSemesterCourseKctkXqMapper.insert(jwSemesterCourseKctkXq);
        }
    }

    @Override
    public IPage<JwSemesterCourseKctk> page(JwSemesterCourseKctkVo vo) {
        IPage<JwSemesterCourseKctk> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseKctkMapper.page(iPage,vo);
        return iPage;
    }
}
