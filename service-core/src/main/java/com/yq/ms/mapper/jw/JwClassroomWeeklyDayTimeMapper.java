package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.jw.JwClassroomWeeklyDayTime;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-教室-每周-每日-排课安排 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwClassroomWeeklyDayTimeMapper extends BaseMapper<JwClassroomWeeklyDayTime> {

    @Delete("DELETE FROM t_jw_classroom_weekly_day_time WHERE classroom_id =#{classroomId} AND weekly_day_id=#{weeklyDayId}")
    Long deleteByClassroomId(@Param("classroomId") Long classroomId,@Param("weeklyDayId") Long weeklyDayId);
    @Delete("DELETE FROM t_jw_classroom_weekly_day_time WHERE id =#{id}")
    Long deleteById(Long id);

    Long cxsfcf(@Param("j") JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime);
}
