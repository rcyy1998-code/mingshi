package com.yq.ms.mapper.contestAndactivity;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.vo.UserVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 签到表 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface AttendanceMapper extends BaseMapper<Attendance> {
    //签到表
    IPage<Attendance> pages(@Param("page") IPage<Attendance> page, @Param("vo") EventDynamicsModel vo);

    IPage<Attendance> activityToAttendance(@Param("page") IPage<Attendance> page, @Param("vo") EventDynamicsModel vo);

    List<Attendance> attendances(@Param("model") EventDynamicsModel  model);

    IPage<Attendance> studentAttendance(@Param("page") IPage<Attendance> page,@Param("vo") UserVo vo);
}
