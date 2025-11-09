package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.service.contestAndactivity.SysDicDataService;
import com.yq.ms.service.contestAndactivity.SysDicService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 字典库 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/sysDic")
public class SysDicController {
    @Resource
    SysDicService service;
    @Resource
    SysDicDataService sysDicDataService;
    /**
     * 添加编辑
     * @param sysDic
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody SysDic sysDic){
        boolean b = service.saveOrUpdate(sysDic);
        return  ApiResult.success(b);
    }

    /**
     * 查询
     * @param pageVo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo pageVo){
        IPage<SysDic> page = service.selectPage(pageVo);
        return  ApiResult.success(page);
    }

    /**
     * 删除
     * @param sysDic
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody SysDic sysDic){
        service.removeById(sysDic);
        List<SysDicData> dic_id = sysDicDataService.list(new QueryWrapper<SysDicData>().eq("dic_id", sysDic.getId()));
        if (dic_id.size()>0)
            sysDicDataService.removeBatchByIds(dic_id);
        return  ApiResult.success();
    }

}

