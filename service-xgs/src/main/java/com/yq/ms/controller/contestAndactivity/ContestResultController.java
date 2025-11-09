package com.yq.ms.controller.contestAndactivity;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.Message;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.ContestResultService;
import com.yq.ms.service.contestAndactivity.MessageService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 赛事结果表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-15
 */
@RestController
@RequestMapping("/contestResult")
public class ContestResultController {
    @Resource
    ContestResultService contestResultService;

    @PostMapping("/detail")
    public ApiResult detail(@RequestBody ContestResult contestResult){
        ContestResult one = contestResultService.getOne(new QueryWrapper<ContestResult>()
                .eq("contest_form_id", contestResult.getContestFormId())
                .eq("contest_extend_id", contestResult.getContestExtendId()));
        return ApiResult.success(one);
    }
}

