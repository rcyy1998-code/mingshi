package com.yq.ms.controller.jw;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.jw.JwClassroomWeeklyDay;
import com.yq.ms.entity.jw.JwClassroomWeeklyDayTime;
import com.yq.ms.service.jw.JwClassroomWeeklyDayTimeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-教室-每周-每日-排课安排 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@RestController
@RequestMapping("/jw-classroom-weekly-day-time")
public class JwClassroomWeeklyDayTimeController {

    @Resource
    JwClassroomWeeklyDayTimeService jwClassroomWeeklyDayTimeService;

    @PostMapping("update")
    public ApiResult update(@RequestBody JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime){
        jwClassroomWeeklyDayTimeService.update(jwClassroomWeeklyDayTime);
        return  ApiResult.ok();
    }

    @PostMapping("delete")
    public ApiResult delete(@RequestBody JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime){
        jwClassroomWeeklyDayTimeService.delete(jwClassroomWeeklyDayTime.getId());
        return  ApiResult.ok();
    }

    @PostMapping("all")
    public ApiResult all(@RequestBody JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime){
        List<JwClassroomWeeklyDayTime> all = jwClassroomWeeklyDayTimeService.all(jwClassroomWeeklyDayTime);
        return  ApiResult.ok().data(all);
    }
}

