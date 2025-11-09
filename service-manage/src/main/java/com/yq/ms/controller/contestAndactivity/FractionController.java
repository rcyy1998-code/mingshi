package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.ExaminationRoom;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.AttendanceService;
import com.yq.ms.service.contestAndactivity.FractionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 打分详情表（多次打分） 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/fraction")
public class FractionController {
    @Resource
    FractionService fractionService;

    /**
     * 打分列表
     * @param model
     * @return
     */
    @PostMapping("pageToManage")
    public ApiResult pageToManage(@RequestBody EventDynamicsModel model){
        IPage<AttendanceModel> page  = fractionService.pageToManage(model);
        return ApiResult.success(page);
    }

    /**
     * 打分详情
     * @param vo
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody PageVo vo){
        AttendanceModel detail = fractionService.detail(vo.getId());
        return ApiResult.success(detail);
    }

    @PostMapping("excel")
    public void excel(@RequestBody EventDynamicsModel model){
        fractionService.excel(model);
    }
}

