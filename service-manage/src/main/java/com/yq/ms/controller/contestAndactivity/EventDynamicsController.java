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
     * 添加/修改/审核
     * @param eventDynamics
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody EventDynamics eventDynamics){
        if (Objects.isNull(eventDynamics.getId())){
            eventDynamics.setExamine(0);
            eventDynamics.setPageView(0L);
        }
        if (Objects.isNull(eventDynamics.getExamine())&&eventDynamics.getExamine()==1){
            EventDynamics byId = eventDynamicsService.getById(eventDynamics.getId());
            List<EventDynamics> dynamic = eventDynamicsService.list(new QueryWrapper<EventDynamics>()
                    .eq("dynamic_type", byId.getDynamicType())
                    .eq("examine",1)
                    .eq("is_month_recommend",0)
                    .orderByAsc("create_time"));
            if (byId.getIsMonthRecommend()==0&&dynamic.size()==5){
                dynamic.get(0).setIsMonthRecommend(1);
                eventDynamicsService.updateById(dynamic.get(0));
            }
        }
        boolean save = eventDynamicsService.saveOrUpdate(eventDynamics);
        return  ApiResult.success(save);
    }

    /**
     * 删除
     * @param eventDynamics
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody EventDynamics eventDynamics){
        boolean b = eventDynamicsService.removeById(eventDynamics);
        return  ApiResult.success(b);
    }

    /**
     * 赛事动态/成果列表-审核列表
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



}

