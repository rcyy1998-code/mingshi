package com.yq.ms.controller.contestAndactivity;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.AreaContestPalace;
import com.yq.ms.service.contestAndactivity.AddressMeritService;
import com.yq.ms.service.contestAndactivity.AreaContestPalaceService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 现场领取地址 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/addressMerit")
public class AddressMeritController {
    @Resource
    AreaContestPalaceService areaContestPalaceService;

    /**
     * 赛区添加修改
     * @param areaContestPalace
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody AreaContestPalace areaContestPalace){
        areaContestPalaceService.add(areaContestPalace);

        return ApiResult.success();
    }

    /**
     * 删除
     * @param areaContestPalace
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody AreaContestPalace areaContestPalace){
        boolean b = areaContestPalaceService.removeById(areaContestPalace);
        return ApiResult.success(b);
    }


}

