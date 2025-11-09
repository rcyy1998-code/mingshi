package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.JwSemesterCourseTeacherQdMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseTimetableMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.jw.JwSemesterCourseTeacherQdService;
import com.yq.ms.utils.HaversineDistanceUtil;
import org.hibernate.validator.constraints.pl.REGON;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;

/**
 * <p>
 * 教务-学期-课程-教师-签到记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Service
@Transactional
public class JwSemesterCourseTeacherQdServiceImpl extends ServiceImpl<JwSemesterCourseTeacherQdMapper, JwSemesterCourseTeacherQd> implements JwSemesterCourseTeacherQdService {

    @Resource
    JwSemesterCourseTeacherQdMapper jwSemesterCourseTeacherQdMapper;
    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Override
    public void qd(JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd) {
        QueryWrapper<JwSemesterCourseTeacherQd> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseTeacherQd.getTimetableId());
        boolean exists = jwSemesterCourseTeacherQdMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("请不要重复签到");
        }
        if (jwSemesterCourseTeacherQd.getLat1()==null || jwSemesterCourseTeacherQd.getLat1().equals("")
                || jwSemesterCourseTeacherQd.getLon1()==null || jwSemesterCourseTeacherQd.getLon1().equals("")){
            throw new MyException("签到失败");
        }
        JwSemesterCourseTimetable timetable = jwSemesterCourseTimetableMapper.selectById(jwSemesterCourseTeacherQd.getTimetableId());
        Long organizationId = timetable.getOrganizationId();
        Organization organization = organizationMapper.selectById(organizationId);

//        BigDecimal s = HaversineDistanceUtil.haversineDistance(jwSemesterCourseTeacherQd.getLat1(), jwSemesterCourseTeacherQd.getLon1(), organization.getLatitude(), organization.getLongitude());
//        if (s.compareTo(new BigDecimal(100))==1){
//            throw new MyException("距离过远,签到失败");
//        }

        jwSemesterCourseTeacherQd.setTeacherId(UserThreadLocal.get().getTeacherId());
        jwSemesterCourseTeacherQd.setType(1);
        jwSemesterCourseTeacherQdMapper.insert(jwSemesterCourseTeacherQd);
    }
}
