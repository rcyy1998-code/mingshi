package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroomWeeklyDay;
import com.yq.ms.vo.JwClassroomWeeklyDayVo;

import java.util.List;

/**
 * <p>
 * 教务-教室-每周-每日 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
public interface JwClassroomWeeklyDayService extends IService<JwClassroomWeeklyDay> {


    List<JwClassroomWeeklyDay> all(JwClassroomWeeklyDayVo vo);

    void update(JwClassroomWeeklyDay jwClassroomWeeklyDay);
}
