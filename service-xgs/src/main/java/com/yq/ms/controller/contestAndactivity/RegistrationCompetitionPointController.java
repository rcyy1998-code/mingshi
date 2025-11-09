package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 报名赛点 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/registrationCompetitionPoint")
public class RegistrationCompetitionPointController {
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;

    /**
     * 报名赛点新增修改
     * @param point
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody RegistrationCompetitionPoint point){
        boolean b = registrationCompetitionPointService.saveOrUpdate(point);
        return ApiResult.success(b);
    }

    /**
     * 删除
     * @param point
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody RegistrationCompetitionPoint point){
        boolean b = registrationCompetitionPointService.removeById(point);
        return ApiResult.success(b);
    }

    /**
     * 我的赛点信息
     * @param model
     * @return
     */
    @PostMapping("pointMessage")
    public ApiResult pointMessage(@RequestBody EventDynamicsModel model){
        List<RegistrationCompetitionPoint> points =  registrationCompetitionPointService.pointMessage(model);
        return ApiResult.success(points);
    }

    /**
     * 当前赛点成绩或者之前的成绩
     * @param model
     * @return
     */
    @PostMapping("nowpointMessage")
    public ApiResult nowpointMessage(@RequestBody EventDynamicsModel model){
        RegistrationCompetitionPoint  point =  registrationCompetitionPointService.nowpointMessage(model);
        return ApiResult.success(point);
    }

}

