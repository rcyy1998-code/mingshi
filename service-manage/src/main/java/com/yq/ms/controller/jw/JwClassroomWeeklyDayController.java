package com.yq.ms.controller.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroom;
import com.yq.ms.entity.jw.JwClassroomWeeklyDay;
import com.yq.ms.service.jw.JwClassroomWeeklyDayService;
import com.yq.ms.vo.JwClassroomWeeklyDayVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-教室-每周-每日 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@RestController
@RequestMapping("/jw-classroom-weekly-day")
public class JwClassroomWeeklyDayController {

    @Resource
    JwClassroomWeeklyDayService jwClassroomWeeklyDayService;

    @PostMapping("all")
    public ApiResult all(@RequestBody JwClassroomWeeklyDayVo vo){
//        if (vo.getOrganizationId()==null){
//            vo.setOrganizationId(UserThreadLocal.get().getOrganizationId());
//        }
        List<JwClassroomWeeklyDay> all = jwClassroomWeeklyDayService.all(vo);
        return  ApiResult.ok().data(all);
    }

    @PostMapping("update")
    public ApiResult update(@RequestBody JwClassroomWeeklyDay jwClassroomWeeklyDay){
        jwClassroomWeeklyDayService.update(jwClassroomWeeklyDay);
        return  ApiResult.ok();
    }
}

