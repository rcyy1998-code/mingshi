package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwClassroomWeeklyDayTime;

import java.util.List;

/**
 * <p>
 * 教务-教室-每周-每日-排课安排 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwClassroomWeeklyDayTimeService extends IService<JwClassroomWeeklyDayTime> {

    void delete(Long id);
    void update(JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime);
    List<JwClassroomWeeklyDayTime> all(JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime);
}
