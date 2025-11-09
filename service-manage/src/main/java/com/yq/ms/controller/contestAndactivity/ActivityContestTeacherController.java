package com.yq.ms.controller.contestAndactivity;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.ActivityContestTeacher;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.service.contestAndactivity.ActivityContestTeacherService;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.ContestService;
import com.yq.ms.service.organization.OrganizationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教师学管师关联赛事活动 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/activityContestTeacher")
public class ActivityContestTeacherController {

    @Resource
    ActivityContestTeacherService activityContestTeacherService;
    @Resource
    OrganizationService organizationService;
    @Resource
    ContestService contestService;
    @Resource
    ActivityService activityService;
    /**
     * 添加修改
     * @param activityContestTeacher
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody ActivityContestTeacher activityContestTeacher){
        activityContestTeacherService.saveOrUpdate(activityContestTeacher);
        return ApiResult.success();
    }

    @PostMapping("list")
    public ApiResult list(@RequestBody EventDynamicsModel model){
        List<ActivityContestTeacher> list;
        if (model.getType()==0){
            list  = activityContestTeacherService.list(new QueryWrapper<ActivityContestTeacher>()
                    .in("contest_type", 0,1)
                    .eq("teacher_id", model.getTeacherId()));
            if (list.size()>0){
                for (ActivityContestTeacher teacher : list) {
                    Organization byId = organizationService.getById(teacher.getPositionId());
                    teacher.setPositionName(byId.getName());
                    Contest byId1 = contestService.getById(teacher.getContestId());
                    teacher.setContestName(byId1.getContestName());
                    if (teacher.getContestType()==1){
                        Contest parent_id = contestService.getById(byId1.getParentId());
                        teacher.setOneContestId(parent_id.getId());
                        teacher.setOneContestName(parent_id.getContestName());
                    }
                }

            }

        }else {
            list  = activityContestTeacherService.list(new QueryWrapper<ActivityContestTeacher>()
                    .eq("contest_type", 2)
                    .eq("teacher_id", model.getTeacherId()));
            if (list.size()>0){
                for (ActivityContestTeacher activityContestTeacher : list) {
                    Organization byId = organizationService.getById(activityContestTeacher.getPositionId());
                    activityContestTeacher.setPositionName(byId.getName());
                    Activity byId1 = activityService.getById(activityContestTeacher.getActivityId());
                    activityContestTeacher.setActivityName(byId1.getActivityName());
                }

            }

        }

        return ApiResult.success(list);
    }


    @PostMapping("remove")
    public ApiResult remove(@RequestBody ActivityContestTeacher activityContestTeacher){
        boolean b = activityContestTeacherService.removeById(activityContestTeacher);
        return ApiResult.success(b);

    }
}

