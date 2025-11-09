package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;
import com.yq.ms.mapper.jw.JwSemesterCourseTeacherQdMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserQdMapper;
import com.yq.ms.mapper.student.StudentMapper;
import com.yq.ms.service.jw.JwSemesterCourseUserQdService;
import com.yq.ms.service.jw.JwSemesterCourseUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-学期-课程-用户-签到记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Service
@Transactional
public class JwSemesterCourseUserQdServiceImpl extends ServiceImpl<JwSemesterCourseUserQdMapper, JwSemesterCourseUserQd> implements JwSemesterCourseUserQdService {

    @Resource
    JwSemesterCourseUserQdMapper jwSemesterCourseUserQdMapper;
    @Resource
    JwSemesterCourseTeacherQdMapper jwSemesterCourseTeacherQdMapper;
    @Resource
    StudentMapper studentMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;

    @Override
    public void qd(JwSemesterCourseUserQd jwSemesterCourseUserQd) {
        QueryWrapper<JwSemesterCourseTeacherQd> jwSemesterCourseTeacherQdQueryWrapper=new QueryWrapper<>();
        jwSemesterCourseTeacherQdQueryWrapper.eq("timetable_id",jwSemesterCourseUserQd.getTimetableId());
        boolean exists1 = jwSemesterCourseTeacherQdMapper.exists(jwSemesterCourseTeacherQdQueryWrapper);
        if (!exists1){
            throw new MyException("当前课次教师未签到,教师签到后学员可签到");
        }
        QueryWrapper<JwSemesterCourseUserQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseUserQd.getTimetableId());
        queryWrapper.eq("student_id",jwSemesterCourseUserQd.getStudentId());
        boolean exists = jwSemesterCourseUserQdMapper.exists(queryWrapper);
        if (exists){
            return;
        }

        jwSemesterCourseUserQd.setUserId(null);
        jwSemesterCourseUserQd.setType(3);
        jwSemesterCourseUserQdMapper.insert(jwSemesterCourseUserQd);
    }

    @Override
    public void ryjd(JwSemesterCourseUserQd jwSemesterCourseUserQd) {
        List<QdlbDto> qdlb = jwSemesterCourseUserMapper.qdlb(jwSemesterCourseUserQd.getTimetableId(),null);
        for (int i = 0; i < qdlb.size(); i++) {
            QdlbDto qdlbDto = qdlb.get(i);
            if (qdlbDto.getQdid()==null && qdlbDto.getQjid()==null){
                jwSemesterCourseUserQd.setStudentId(qdlbDto.getStudentId());
                jwSemesterCourseUserQd.setTimetableId(qdlbDto.getId());
                qd(jwSemesterCourseUserQd);
            }
        }
    }
}
