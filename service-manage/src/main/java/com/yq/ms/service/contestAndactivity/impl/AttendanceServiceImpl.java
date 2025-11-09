package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.model.AttendanceExcel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.vo.UserVo;
import com.yq.ms.mapper.contestAndactivity.AttendanceMapper;
import com.yq.ms.service.contestAndactivity.AttendanceService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.utils.ExcelUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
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
    public void excel(EventDynamicsModel vo) {
        IPage<Attendance> page = new Page<>(vo.getPage(), vo.getSize());
        page = attendanceMapper.pages(page,vo);
        if (!page.getRecords().isEmpty()){
            List excels = new ArrayList<AttendanceExcel>();
            for (Attendance record : page.getRecords()) {
                AttendanceExcel excel = new AttendanceExcel();
                excel.setStuName(record.getStuName());
                excel.setPhone(record.getPhone());
                excel.setAttendanceTime(DateTimeUtil.getStrDateTime(record.getAttendanceTime()));
                excel.setContestName(record.getContestName());
                excel.setWechatName(record.getWechatName());
                excel.setAttendanceNumber(record.getAttendanceNumber());
                if (!Objects.isNull(record.getAttendanceType())&&record.getAttendanceType()==0)
                    excel.setAttendanceType("扫码签到");
                else if ((!Objects.isNull(record.getAttendanceType())&&record.getAttendanceType()==1))
                    excel.setAttendanceType("教师/学管师代签");
                else
                    excel.setAttendanceType("未签到");
                excels.add(excel);
            }
            ExcelUtil.doWrite("签到表","",AttendanceExcel.class,excels);
        }

    }

    @Override
    public IPage<Attendance> studentAttendance(UserVo vo) {
         IPage<Attendance> page = new Page<>(vo.getPage(),vo.getSize());
         page = attendanceMapper.studentAttendance(page,vo);
        return page;
    }
}
