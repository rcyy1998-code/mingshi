package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.AttendanceMapper;
import com.yq.ms.mapper.contestAndactivity.StudentRegistrationMapper;
import com.yq.ms.service.contestAndactivity.AttendanceService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 签到表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class AttendanceServiceImpl extends ServiceImpl<AttendanceMapper, Attendance> implements AttendanceService {
    @Resource
    AttendanceMapper attendanceMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Override
    public IPage<Attendance> selectPage(EventDynamicsModel vo) {
        IPage<Attendance> page = new Page<>(vo.getPage(), vo.getSize());
        page = attendanceMapper.pages(page,vo);
        return page;
    }

    @Override
    public IPage<Attendance> activityToAttendance(EventDynamicsModel model) {
        IPage<Attendance> page =  new Page<>(model.getPage(),model.getSize());
        page = attendanceMapper.activityToAttendance(page,model);
        return page;
    }

    @Override
    public List<Attendance> attendances(EventDynamicsModel model) {
        List<Attendance> attendances =  attendanceMapper.attendances(model);
        if (attendances.size()>0){
            for (Attendance attendance : attendances) {
                StudentRegistration studentRegistration = studentRegistrationMapper.selectById(attendance.getContentFormId());
                attendance.setImg(studentRegistration.getImg());
            }
        }
        return attendances;
    }
}
