package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EnrtyCompetitionModel;
import com.yq.ms.entity.contestAndactivity.EventDynamics;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.EventDynamicsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 赛事动态 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/eventDynamics")
public class EventDynamicsController {
    @Resource
    EventDynamicsService eventDynamicsService;
    /**
     * 赛事动态/成果列表
     * @param pageVo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody EventDynamicsModel pageVo){
        IPage<EventDynamics>  page =  eventDynamicsService.selPage(pageVo);
        return ApiResult.success(page);
    }

    /**
     * 详情
     * @param eventDynamics
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody EventDynamics eventDynamics){
        //todo
        EventDynamics dynamics =  eventDynamicsService.detail(eventDynamics.getId());
        return ApiResult.success(dynamics);
    }

    /**
     * 浏览量
     * @param eventDynamics
     * @return
     */
    @PostMapping("pageView")
    public ApiResult pageView(@RequestBody EventDynamics eventDynamics){

        EventDynamics dynamics = eventDynamicsService.getById(eventDynamics);
        dynamics.setPageView(dynamics.getPageView()+1);
        boolean b = eventDynamicsService.saveOrUpdate(dynamics);
        return ApiResult.success(b);
    }

    /**
     * banner循环的数据
     * @param eventDynamics
     * @return
     */
    @PostMapping("banner")
    public ApiResult banner(@RequestBody EventDynamics eventDynamics){
        List<EventDynamics> list = eventDynamicsService.list(new QueryWrapper<EventDynamics>()
                .eq("examine", 1)
                .eq("is_month_recommend", 0)
                .eq("dynamic_type", eventDynamics.getDynamicType()));
        return ApiResult.success(list);
    }

}

