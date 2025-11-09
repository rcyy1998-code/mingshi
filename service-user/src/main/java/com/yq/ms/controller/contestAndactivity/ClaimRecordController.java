package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.AddressMerit;
import com.yq.ms.entity.contestAndactivity.ClaimRecord;
import com.yq.ms.entity.contestAndactivity.Merit;
import com.yq.ms.service.contestAndactivity.AddressMeritService;
import com.yq.ms.service.contestAndactivity.ClaimRecordService;
import com.yq.ms.service.contestAndactivity.MeritService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 领取记录 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/claimRecord")
public class ClaimRecordController {
    @Resource
    ClaimRecordService claimRecordService;
    @Resource
    MeritService meritService;
    /**
     *  奖状领取添加
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody ClaimRecord claimRecord){
        boolean b = claimRecordService.saveOrUpdate(claimRecord);
        return ApiResult.success(b);
    }

    /**
     * 奖励领取记录
     * @param claimRecord
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody ClaimRecord claimRecord){
        ClaimRecord content_form_id = claimRecordService.getOne(new QueryWrapper<ClaimRecord>()
                .eq("content_form_id", claimRecord.getContentFormId()));
        Merit byId = meritService.getById(content_form_id.getMeritId());
        content_form_id.setPointId(byId.getContestExtendId());
        return ApiResult.success(content_form_id);
    }
}

