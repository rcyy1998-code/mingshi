package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.service.contestAndactivity.SysDicDataService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 字典数据表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/sysDicData")
public class SysDicDataController {
    @Resource
    SysDicDataService service;

    /**
     * 添加编辑
     * @param sysDicData
     * @return
     */
    @PostMapping("saveOrUpdate")
    public ApiResult saveOrUpdate(@RequestBody SysDicData sysDicData){
        boolean b = service.saveOrUpdate(sysDicData);
        return  ApiResult.success(b);
    }

    /**
     * 列表查询
     * @param sysDicData
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody SysDicData sysDicData){
        List<SysDicData> dicData = service.list(new QueryWrapper<SysDicData>()
                .eq("dic_id", sysDicData.getDicId()).orderByAsc("sort_num"));
        return  ApiResult.success(dicData);
    }

    /**
     * 删除
     * @param sysDicData
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody SysDicData sysDicData){
        boolean b = service.removeById(sysDicData);
        return  ApiResult.success(b);
    }

}

