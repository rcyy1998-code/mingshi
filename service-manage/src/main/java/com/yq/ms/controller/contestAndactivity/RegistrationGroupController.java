package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.QueryChainWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.GroupCategory;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.RegistrationGroup;
import com.yq.ms.service.contestAndactivity.GroupCategoryService;
import com.yq.ms.service.contestAndactivity.RegistrationGroupService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 报名组别表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/registrationGroup")
public class RegistrationGroupController {
    @Resource
    RegistrationGroupService registrationGroupService;
    @Resource
    GroupCategoryService groupCategoryService;

    /**
     * 报名组别新增修改
     * @param registrationGroup
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody RegistrationGroup  registrationGroup){
        boolean b = registrationGroupService.saveOrUpdate(registrationGroup);
        return ApiResult.success(b);
    }

    /**
     * 组别和类别的删除
     * @param group
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody RegistrationGroup group){
        registrationGroupService.removeById(group);
        List<GroupCategory> categories = groupCategoryService.list(new QueryWrapper<GroupCategory>().eq("group_id", group.getId()));
        if (categories.size()>0)
            groupCategoryService.removeByIds(categories);
        return ApiResult.success();
    }

    /**
     * 赛事下组别类别查询
     * @param contest
     * @return
     */
    @PostMapping("type")
    public ApiResult type(@RequestBody Contest contest){
        List<RegistrationGroup> registrationGroups = registrationGroupService.list(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", contest.getId()));
        for (RegistrationGroup registrationGroup : registrationGroups) {
            List<GroupCategory> group_id = groupCategoryService.list(new QueryWrapper<GroupCategory>()
                    .eq("group_id", registrationGroup.getId()));
            registrationGroup.setGroupCategories(group_id);
        }
        return ApiResult.success();
    }
}

