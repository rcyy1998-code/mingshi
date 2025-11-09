package com.yq.ms.controller.contestAndactivity;


import cn.hutool.core.util.IdcardUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.ContestFormTeam;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ContestFormTeamService;
import com.yq.ms.utils.RandomNumber;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 比赛报名团队表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-09
 */
@RestController
@RequestMapping("/contestFormTeam")
public class ContestFormTeamController {
    @Resource
    ContestFormTeamService contestFormTeamService;

    /**
     * 创建团队
     * @param contestFormTeam
     * @return
     */
    @PostMapping("save")
    public ApiResult save(@RequestBody ContestFormTeam contestFormTeam){
        User user = UserThreadLocal.get();
        contestFormTeam.setCreateUserId(user.getId());
        contestFormTeam.setIsLeader(1);
        contestFormTeam.setState(0);
        contestFormTeam.setHasCancel(0);
        String birth = IdcardUtil.getBirth(contestFormTeam.getIdCard());
        contestFormTeam.setBirthday(birth);
        long random = RandomNumber.getRandom();
        contestFormTeam.setTeamId(random);
        boolean save = contestFormTeamService.save(contestFormTeam);
        return ApiResult.success(save);
    }

    @PostMapping("list")
    public ApiResult list(@RequestBody ContestFormTeam contestFormTeam){
        List<ContestFormTeam> list = contestFormTeamService.list(new QueryWrapper<ContestFormTeam>().eq("team_id", contestFormTeam.getTeamId())
                .orderByAsc("is_leader"));
        return ApiResult.success(list);
    }

    @PostMapping("remove")
    public ApiResult remove(@RequestBody ContestFormTeam contestFormTeam){

        contestFormTeamService.removeById(contestFormTeam);
        return ApiResult.success();
    }
}

