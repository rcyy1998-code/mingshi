package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.dto.XgsKcDto;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;
import com.yq.ms.entity.jw.JwSemesterCourseXgs;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherTeamMember;
import com.yq.ms.mapper.jw.JwSemesterCourseTeacherQdMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserQdMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseXgsMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.mapper.teacher.TeacherTeamMemberMapper;
import com.yq.ms.service.jw.JwSemesterCourseXgsService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.XgsKcVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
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
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwSemesterCourseUserQdMapper jwSemesterCourseUserQdMapper;
    @Resource
    JwSemesterCourseTeacherQdMapper jwSemesterCourseTeacherQdMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;

    @Override
    public IPage<XgsKcDto> kclb(XgsKcVo vo) {

        vo.setTeacherId(UserThreadLocal.get().getTeacherId());
        vo.setRq(DateTimeUtil.getStrDateTime3(new Date()));
        IPage<XgsKcDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseXgsMapper.kclb(iPage,vo);
        return iPage;
    }

    @Override
    public List<QdlbDto> qdxy(JwSemesterCourseUser jwSemesterCourseUser) {
        Long teacherId = UserThreadLocal.get().getTeacherId();
        QueryWrapper<JwSemesterCourseTeacherQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseUser.getId());
        queryWrapper.eq("teacher_id",teacherId);
        JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd = jwSemesterCourseTeacherQdMapper.selectOne(queryWrapper);

        TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherId);

        QdlbDto qdlbDto=new QdlbDto();
        qdlbDto.setStudentName(teacherInformation.getName());
        qdlbDto.setImg(teacherInformation.getXxz());
        qdlbDto.setStudentId(teacherInformation.getId());
        qdlbDto.setId(jwSemesterCourseUser.getId());
        if (teacherInformation.getPhone()!=null && teacherInformation.getPhone().length()>=11){
            qdlbDto.setPhone(teacherInformation.getPhone().substring(0,3)+"****"+teacherInformation.getPhone().substring(7,11));
        }

        if (jwSemesterCourseTeacherQd!=null){
            qdlbDto.setQdid(1L);
        }
        List<QdlbDto> list=new ArrayList<>();
        list.add(qdlbDto);
        List<QdlbDto> qdxy = jwSemesterCourseUserMapper.qdxy(jwSemesterCourseUser.getId(),jwSemesterCourseUser.getName());
        list.addAll(qdxy);
        return list;
    }

    @Override
    public List<QdlbDto> qdlb(JwSemesterCourseUser jwSemesterCourseUser) {
        Long teacherId = UserThreadLocal.get().getTeacherId();
        QueryWrapper<JwSemesterCourseTeacherQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseUser.getId());
        queryWrapper.eq("teacher_id",teacherId);
        JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd = jwSemesterCourseTeacherQdMapper.selectOne(queryWrapper);

        List<QdlbDto> list=new ArrayList<>();
        if (jwSemesterCourseTeacherQd!=null){
            TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherId);

            QdlbDto qdlbDto=new QdlbDto();
            qdlbDto.setStudentName(teacherInformation.getName());
            qdlbDto.setImg(teacherInformation.getXxz());
            qdlbDto.setStudentId(teacherInformation.getId());
            qdlbDto.setId(jwSemesterCourseUser.getId());
            if (teacherInformation.getPhone()!=null && teacherInformation.getPhone().length()>=11){
                qdlbDto.setPhone(teacherInformation.getPhone().substring(0,3)+"****"+teacherInformation.getPhone().substring(7,11));
            }

            if (jwSemesterCourseTeacherQd!=null){
                qdlbDto.setQdid(1L);
                qdlbDto.setQdsj(jwSemesterCourseTeacherQd.getCreateTime());
                qdlbDto.setType(jwSemesterCourseTeacherQd.getType());
            }
            list.add(qdlbDto);
        }

        List<QdlbDto> qdlb = jwSemesterCourseUserMapper.qdlb(jwSemesterCourseUser.getId(),jwSemesterCourseUser.getName());
        list.addAll(qdlb);
        return list;
    }

    @Override
    public void xydq(JwSemesterCourseUserQd jwSemesterCourseUserQd) {
        QueryWrapper<JwSemesterCourseUserQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseUserQd.getTimetableId());
        queryWrapper.eq("student_id",jwSemesterCourseUserQd.getStudentId());
        boolean exists = jwSemesterCourseUserQdMapper.exists(queryWrapper);
        if (exists){
            return;
        }

        jwSemesterCourseUserQd.setType(2);
        jwSemesterCourseUserQdMapper.insert(jwSemesterCourseUserQd);
    }

    @Override
    public void jsdq(JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd) {

        QueryWrapper<JwSemesterCourseTeacherQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseTeacherQd.getTimetableId());
        queryWrapper.eq("teacher_id",jwSemesterCourseTeacherQd.getTeacherId());
        boolean exists = jwSemesterCourseTeacherQdMapper.exists(queryWrapper);
        if (exists){
           return;
        }

        jwSemesterCourseTeacherQd.setType(2);
        jwSemesterCourseTeacherQdMapper.insert(jwSemesterCourseTeacherQd);
    }

    @Override
    public void ryjd(JwSemesterCourseUser jwSemesterCourseUser) {
        List<QdlbDto> qdlb = qdlb(jwSemesterCourseUser);
        for (int i = 0; i < qdlb.size(); i++) {
            QdlbDto qdlbDto = qdlb.get(i);
            if (i==0){
                JwSemesterCourseUserQd jwSemesterCourseUserQd=new JwSemesterCourseUserQd();
                jwSemesterCourseUserQd.setTimetableId(jwSemesterCourseUser.getId());
                jwSemesterCourseUserQd.setStudentId(qdlbDto.getStudentId());
                xydq(jwSemesterCourseUserQd);
            }else {
                JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd=new JwSemesterCourseTeacherQd();
                jwSemesterCourseTeacherQd.setTimetableId(jwSemesterCourseUser.getId());
                jwSemesterCourseTeacherQd.setTeacherId(qdlbDto.getStudentId());
                jsdq(jwSemesterCourseTeacherQd);
            }
        }
    }
}
