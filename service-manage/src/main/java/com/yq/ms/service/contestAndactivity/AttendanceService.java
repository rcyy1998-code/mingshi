package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.vo.UserVo;

/**
 * <p>
 * 签到表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface AttendanceService extends IService<Attendance> {


    IPage<Attendance> selectPage(EventDynamicsModel vo);

    IPage<Attendance> activityToAttendance(EventDynamicsModel model);

    void excel(EventDynamicsModel vo);

    IPage<Attendance> studentAttendance(UserVo vo);
}
