package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.jw.JwSemesterCourseUserQj;
import com.yq.ms.mapper.jw.JwSemesterCourseUserQjMapper;
import com.yq.ms.service.jw.JwSemesterCourseUserQjService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-用户-请假记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Service
@Transactional
public class JwSemesterCourseUserQjServiceImpl extends ServiceImpl<JwSemesterCourseUserQjMapper, JwSemesterCourseUserQj> implements JwSemesterCourseUserQjService {

    @Resource
    JwSemesterCourseUserQjMapper jwSemesterCourseUserQjMapper;
    @Override
    public void qj(JwSemesterCourseUserQj jwSemesterCourseUserQj) {
        QueryWrapper<JwSemesterCourseUserQj> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("timetable_id",jwSemesterCourseUserQj.getTimetableId());
        queryWrapper.eq("student_id",jwSemesterCourseUserQj.getStudentId());
        boolean exists = jwSemesterCourseUserQjMapper.exists(queryWrapper);
        if (exists){
            return;
        }


        jwSemesterCourseUserQj.setUserId(UserThreadLocal.get().getId());
        jwSemesterCourseUserQjMapper.insert(jwSemesterCourseUserQj);
    }
}
