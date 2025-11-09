package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseXgsDto;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.jw.*;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.jw.*;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.jw.JwSemesterCourseXgsService;
import com.yq.ms.vo.JwSemesterCourseXgsVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学管师 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-19
 */
@Service
@Transactional
public class JwSemesterCourseXgsServiceImpl extends ServiceImpl<JwSemesterCourseXgsMapper, JwSemesterCourseXgs> implements JwSemesterCourseXgsService {

    @Resource
    JwSemesterCourseXgsMapper jwSemesterCourseXgsMapper;
    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;
    @Resource
    JwSemesterCourseUserQdMapper jwSemesterCourseUserQdMapper;
    @Resource
    JwSemesterCourseTeacherQdMapper jwSemesterCourseTeacherQdMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;

    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Override
    public void update(JwSemesterCourseXgsVo vo) {
//        jwSemesterCourseXgsMapper.deleteAll(vo.getTeacherId());
        for (int i = 0; i < vo.getIds().size(); i++) {
            Long id = vo.getIds().get(i);
            JwSemesterCourseXgs jwSemesterCourseXgs=new JwSemesterCourseXgs();
            JwSemesterCourse jwSemesterCourse = jwSemesterCourseMapper.selectById(id);

            QueryWrapper<JwSemesterCourseXgs> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("semester_id",jwSemesterCourse.getSemesterId());
            queryWrapper.eq("organization_id",jwSemesterCourse.getOrganizationId());
            queryWrapper.eq("course_id",jwSemesterCourse.getCourseId());
            queryWrapper.eq("teacher_id",vo.getTeacherId());
            boolean exists = jwSemesterCourseXgsMapper.exists(queryWrapper);
            if (exists){
                continue;
            }
            jwSemesterCourseXgs.setTeacherId(vo.getTeacherId());
            jwSemesterCourseXgs.setSemesterId(jwSemesterCourse.getSemesterId());
            jwSemesterCourseXgs.setOrganizationId(jwSemesterCourse.getOrganizationId());
            jwSemesterCourseXgs.setCourseId(jwSemesterCourse.getCourseId());
            jwSemesterCourseXgsMapper.insert(jwSemesterCourseXgs);
        }

    }

    @Override
    public void delete(JwSemesterCourseXgsVo vo) {
        jwSemesterCourseXgsMapper.deleteById(vo.getId());
    }


    @Override
    public List<JwSemesterCourseXgsDto> kfp(JwSemesterCourseXgsVo vo) {
        Long teacherId = vo.getTeacherId();
        if (UserThreadLocal.get().getOrganizationId()==-1){
            vo.setOrganizationId(null);
        }else {
            TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherId);
            Long organizationId = teacherInformation.getOrganizationId();
            vo.setOrganizationId(organizationId);
        }

        List<JwSemesterCourseXgsDto> all = jwSemesterCourseXgsMapper.kfp(vo);
        return all;
    }

    @Override
    public List<JwCourse> yfp(JwSemesterCourseXgsVo vo) {
        List<JwCourse> yfp = jwSemesterCourseXgsMapper.yfp(vo);
        return yfp;
    }


    @Override
    public List<QdlbDto> qdlb(JwSemesterCourseUser jwSemesterCourseUser) {

        QueryWrapper<JwSemesterCourseTeacherQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseUser.getId());
        JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd = jwSemesterCourseTeacherQdMapper.selectOne(queryWrapper);
        JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseUser.getId());
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(timetable.getTeacherId());


        QdlbDto qdlbDto=new QdlbDto();
        qdlbDto.setStudentName(teacherInformation.getName());
        qdlbDto.setTeacherName(teacherInformation.getName());
        qdlbDto.setImg(teacherInformation.getXxz());
        qdlbDto.setStudentId(teacherInformation.getId());
        qdlbDto.setId(jwSemesterCourseUser.getId());
        qdlbDto.setDqkc(timetable.getDqkc());
        qdlbDto.setSf("教师");
        if (teacherInformation.getPhone()!=null && teacherInformation.getPhone().length()>=11){
            qdlbDto.setPhone(teacherInformation.getPhone().substring(0,3)+"****"+teacherInformation.getPhone().substring(7,11));
        }
        JwCourse course = jwCourseMapper.selectById(timetable.getCourseId());
        if (course!=null){
            qdlbDto.setCourseName(course.getName());
        }
        JwSpeciality dl = jwSpecialityMapper.selectById(course.getDlId());
        if (dl!=null){
            qdlbDto.setDlName(dl.getName());
        }
        JwSpeciality zy = jwSpecialityMapper.selectById(course.getZyId());
        if (zy!=null){
            qdlbDto.setZyName(zy.getName());
        }
        JwSpeciality bx = jwSpecialityMapper.selectById(course.getBxId());
        if (bx!=null){
            qdlbDto.setBxName(bx.getName());
        }

        if (jwSemesterCourseTeacherQd!=null){
            qdlbDto.setQdid(1L);
            qdlbDto.setQdsj(jwSemesterCourseTeacherQd.getCreateTime());
            qdlbDto.setType(jwSemesterCourseTeacherQd.getType());
        }
        List<QdlbDto> list=new ArrayList<>();
        if (jwSemesterCourseUser.getType()!=null){
            if (jwSemesterCourseUser.getType()==1){
                list.add(qdlbDto);
            }else {
                List<QdlbDto> qdlb = jwSemesterCourseUserMapper.qdlb(jwSemesterCourseUser.getId(),jwSemesterCourseUser.getName());
                list.addAll(qdlb);
            }
        }else {
            list.add(qdlbDto);
            List<QdlbDto> qdlb = jwSemesterCourseUserMapper.qdlb(jwSemesterCourseUser.getId(),jwSemesterCourseUser.getName());
            list.addAll(qdlb);
        }

        return list;
    }
}
