package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.GroupCategory;
import com.yq.ms.entity.contestAndactivity.RegistrationGroup;
import com.yq.ms.service.contestAndactivity.GroupCategoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 组别下的类别 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/groupCategory")
public class GroupCategoryController {
    @Resource
    GroupCategoryService groupCategoryService;
    /**
     * 新增修改
     * @param category
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody GroupCategory category){
        boolean b = groupCategoryService.saveOrUpdate(category);
        return ApiResult.success(b);
    }

    /**
     * 类别删除
     * @param category
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody GroupCategory category){
        boolean b = groupCategoryService.removeById(category);
        return ApiResult.success(b);
    }

    /**
     * 类别列表
     * @param category
     * @return
     */
    @PostMapping("list")
    public ApiResult list(@RequestBody GroupCategory category){
        List<GroupCategory> categories = groupCategoryService.list(new QueryWrapper<GroupCategory>().eq("group_id", category.getGroupId()));
        return ApiResult.success(categories);
    }

}

