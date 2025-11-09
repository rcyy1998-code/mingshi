package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.ClaimRecord;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.ClaimRecordService;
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

    /**
         * 邮寄记录列表
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("page")
    public ApiResult page (@RequestBody EventDynamicsModel eventDynamicsModel){
        IPage<ClaimRecord> pages = claimRecordService.pages(eventDynamicsModel);
        return ApiResult.success(pages);
    }

    @PostMapping("excel")
    public void excel (@RequestBody EventDynamicsModel eventDynamicsModel){
        claimRecordService.excel(eventDynamicsModel);

    }
}

