package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.AreaContestPalace;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.service.contestAndactivity.AreaContestPalaceService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 赛区关联地区或者少年宫表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/areaContestPalace")
public class AreaContestPalaceController {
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

    @PostMapping("list")
    public ApiResult list(@RequestBody Contest contest){
        List<AreaContestPalace> list = areaContestPalaceService.list(new QueryWrapper<AreaContestPalace>()
                .eq("zone_id", contest.getId()));
        return ApiResult.success(list);
    }

}

