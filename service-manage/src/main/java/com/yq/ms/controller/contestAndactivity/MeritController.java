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
import java.util.Objects;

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
     * 创建修改奖状邮寄
     * @param merit
     * @return
     */
    @PostMapping("/add")
    public ApiResult add(@RequestBody Merit merit){
        meritService.saveOrUpdate(merit);
        if (merit.getAddressMerits().size()>0){
            merit.getAddressMerits().stream().forEach(addressMerit -> {
                addressMerit.setMeritId(merit.getId());
                addressMeritService.saveOrUpdate(addressMerit);
            });
        }
        return ApiResult.success();
    }

    /**
     * 修改
     * @param merit
     * @return
     */
    @PostMapping("/update")
    public ApiResult update(@RequestBody Merit merit){
        boolean b = meritService.saveOrUpdate(merit);
        if (merit.getPaymentType()==1){
            addressMeritService.remove(new QueryWrapper<AddressMerit>()
                    .eq("merit_id",merit.getId()));
        }
        return ApiResult.success(b);
    }

    /**
     * 删除
     * @param merit
     * @return
     */
    @PostMapping("/remove")
    public ApiResult remove(@RequestBody Merit merit){
        meritService.removeById(merit);
        addressMeritService.remove(new QueryWrapper<AddressMerit>()
                .eq("merit_id",merit.getId()));
        return ApiResult.success();
    }

    /**
     * 列表
     * @param model
     * @return
     */
    @PostMapping("/pageToMerit")
    public ApiResult pageToMerit(@RequestBody EventDynamicsModel model){
        IPage<Merit> page =  meritService.pageToMerit(model);
        return ApiResult.success(page);
    }

    /**
     * 详情
     * @param model
     * @return
     */
    @PostMapping("/detail")
    public ApiResult detail(@RequestBody EventDynamicsModel model){
        Merit detail = meritService.detail(model.getId());
        return ApiResult.success(detail);
    }

}

