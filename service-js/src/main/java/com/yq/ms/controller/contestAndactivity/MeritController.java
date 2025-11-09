package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.AddressMerit;
import com.yq.ms.entity.contestAndactivity.Merit;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.AddressMeritService;
import com.yq.ms.service.contestAndactivity.MeritService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 奖状创建表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/merit")
public class MeritController {
    @Resource
    MeritService meritService;
    @Resource
    AddressMeritService addressMeritService;
    /**
     * 奖励线下区域领取详情
     * @param merit
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody Merit merit){
        Merit one = meritService.getOne(new QueryWrapper<Merit>()
                .eq("contest_extend_id", merit.getContestExtendId()));
        List<AddressMerit> addressMerits = addressMeritService.list(new QueryWrapper<AddressMerit>()
                .eq("merit_id", one.getId()));
        one.setAddressMerits(addressMerits);
        return ApiResult.success(one);
    }
}

