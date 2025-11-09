package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.Fraction;
import com.yq.ms.entity.contestAndactivity.UpdateScore;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.AttendanceService;
import com.yq.ms.service.contestAndactivity.FractionService;
import com.yq.ms.service.contestAndactivity.UpdateScoreService;
import com.yq.ms.service.organization.OrganizationService;
import com.yq.ms.service.permission.UserService;
import org.apache.commons.math3.fraction.FractionConversionException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 修改分数记录表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/updateScore")
public class UpdateScoreController {
    @Resource
    UpdateScoreService updateScoreService;
    @Resource
    AttendanceService attendanceService;
    @Resource
    FractionService fractionService;
    @Resource
    OrganizationService organizationService;
    @Resource
    UserService userService;

    @PostMapping("list")
    public ApiResult list(@RequestBody PageVo vo){
        Attendance byId = attendanceService.getById(vo.getId());
        List<Fraction> list = fractionService.list(new QueryWrapper<Fraction>()
                .eq("contest_extend_id", byId.getContestExtendId())
                .eq("contest_form_id", byId.getContentFormId()));
        List<Long> collect = list.stream().map(Fraction::getId).collect(Collectors.toList());
        List<UpdateScore> updateScores = updateScoreService.list(new QueryWrapper<UpdateScore>().in("fraction_id", collect));
        if (updateScores.size()>0){
            for (UpdateScore updateScore : updateScores) {
                Fraction byId1 = fractionService.getById(updateScore.getFractionId());
                updateScore.setTimes(byId1.getTimes());
                User userServiceById = userService.getById(byId1.getUserId());
                updateScore.setJudgeName(userServiceById.getWechatName());
                if (!Objects.isNull(updateScore.getPositionId())){
                    Organization byId2 = organizationService.getById(updateScore.getPositionId());
                    updateScore.setPositionName(byId2.getName());
                    User byId3 = userService.getById(updateScore.getUserId());
                    updateScore.setUserName(byId3.getNickname());
                }else {
                    User byId3 = userService.getById(updateScore.getUserId());
                    updateScore.setUserName(byId3.getWechatName());
                }
            }
        }
        return ApiResult.success(updateScores);
    }

    @PostMapping("add")
    public ApiResult add(@RequestBody UpdateScore updateScore){
        Fraction byId = fractionService.getById(updateScore.getFractionId());
        byId.setScore(updateScore.getAfterScore());
        fractionService.saveOrUpdate(byId);
        User user = UserThreadLocal.get();
        updateScore.setUserId(user.getId());
        updateScoreService.saveOrUpdate(updateScore);
        return ApiResult.success();
    }
}

