package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.StudentToAreaAndGroup;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.contestAndactivity.AttendanceInstallMapper;
import com.yq.ms.mapper.contestAndactivity.RegistrationGroupMapper;
import com.yq.ms.service.contestAndactivity.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 赛事表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/contest")
public class ContestController {
    @Resource
    ContestService contestService;
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;
    @Resource
    RegistrationGroupService registrationGroupService;
    @Resource
    GroupCategoryService groupCategoryService;
    @Resource
    AttendanceInstallService attendanceInstallService;
    @Resource
    JudgesService judgesService;
    @Resource
    MeritService meritService;
    @Resource
    MessageService messageService;
    @Resource
    ActivityContestTeacherService activityContestTeacherService;
    /**
     * 杯赛创建
     * @param contestModel
     * @return
     */
    @PostMapping("addCup")
    public ApiResult add(@RequestBody ContestModel contestModel){
        contestService.add(contestModel);
        return ApiResult.success();
    }

    /**
     * 整体大的联赛添加
     * @param contest
     * @return
     */
    @PostMapping("addLeague")
    public ApiResult addLeague(@RequestBody Contest contest){
        User user = UserThreadLocal.get();
        contest.setCreateUserId(user.getOrganizationId());
        boolean save = contestService.save(contest);
        return ApiResult.success(save);
    }

    /**
     * 杯赛详情
     * @param contest
     * @return
     */
    @PostMapping("cupDetail")
    public ApiResult cupDetail(@RequestBody Contest contest){
        ContestModel contestModel =  contestService.cupDetail(contest.getId());
        return ApiResult.success(contestModel);
    }

    /**
     * 审核
     * @param contest
     * @return
     */
    @PostMapping("examine")
    public ApiResult examine(@RequestBody Contest contest){
        Contest byId = contestService.getById(contest.getId());
        if (byId.getContestType()==1){
            List<Contest> contests = contestService.list(new QueryWrapper<Contest>().eq("parent_id", contest.getId()));
            contests.stream().forEach(contest1 -> contest1.setExamine(contest.getExamine()));
            contestService.updateBatchById(contests);
        }
        contestService.saveOrUpdate(contest);
        if (contest.getExamine()==1){
            if (byId.getContestType()==0){
                List<RegistrationCompetitionPoint> list = registrationCompetitionPointService
                        .list(new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id", contest.getId())
                                .orderByAsc("create_time"));
                list.get(0).setEnable(1);
                registrationCompetitionPointService.updateById(list.get(0));
            }else {
                List<Contest> ones =  contestService.list(new QueryWrapper<Contest>()
                        .eq("parent_id",contest.getId()));
                for (Contest one : ones) {
                    List<RegistrationCompetitionPoint> list = registrationCompetitionPointService
                            .list(new QueryWrapper<RegistrationCompetitionPoint>()
                                    .eq("contest_id", one.getId())
                                    .orderByAsc("create_time"));
                    list.get(0).setEnable(1);
                    registrationCompetitionPointService.updateById(list.get(0));
                }
            }
        }
        return ApiResult.success();
    }

    /**
     * 联赛详情
     * @param contest
     * @return
     */
    @PostMapping("matchDetail")
    public ApiResult matchDetail(@RequestBody Contest contest){
        Contest contests =  contestService.matchDetail(contest.getId());
        return ApiResult.success(contests);
    }

    /**
     * 赛事审核列表
     * @param vo
     * @return
     */
    @PostMapping("examineList")
    public ApiResult examineList(@RequestBody PageVo vo){
        IPage<Contest> page =  contestService.examineList(vo);
        return ApiResult.success(page);
    }

    /**
     * 编辑
     * @param contest
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody Contest contest){
        boolean b = contestService.updateById(contest);
        return ApiResult.success(b);
    }

    /**
     * 删除
     * @param contest
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody Contest contest){
        Contest serviceById = contestService.getById(contest);
        if (serviceById.getContestType()==1){
            List<Contest> parentId = contestService.list(new QueryWrapper<Contest>().eq("parent_id", contest.getId()));
            if (parentId.size()>0){
                contestService.removeByIds(parentId);
                for (Contest contest1 : parentId) {
                    attendanceInstallService.remove(new QueryWrapper<AttendanceInstall>()
                            .eq("contest_id",contest1.getId()));
                    judgesService.remove(new QueryWrapper<Judges>().eq("contest_id",contest1.getId()));
                    meritService.remove(new QueryWrapper<Merit>().eq("contest_id",contest1.getId()));
                    messageService.remove(new QueryWrapper<Message>()
                            .eq("contest_id",contest1.getId()));
                    activityContestTeacherService.remove(new QueryWrapper<ActivityContestTeacher>()
                            .eq("contest_id",contest1.getId()));
                }
            }
        }else {
        attendanceInstallService.remove(new QueryWrapper<AttendanceInstall>()
                .eq("contest_id",contest.getId()));
        judgesService.remove(new QueryWrapper<Judges>().eq("contest_id",contest.getId()));
        meritService.remove(new QueryWrapper<Merit>().eq("contest_id",contest.getId()));
            messageService.remove(new QueryWrapper<Message>()
                    .eq("contest_id",contest.getId()));
            activityContestTeacherService.remove(new QueryWrapper<ActivityContestTeacher>()
                    .eq("contest_id",contest.getId()));
        }
        boolean b = contestService.removeById(contest);
        return ApiResult.success(b);
    }

    /**
     * 杯赛联赛新添加
     * @param contestModel
     * @return
     */
    @PostMapping("addNew")
    public ApiResult addNew(@RequestBody ContestModel contestModel){
        contestService.addNew(contestModel);
        return ApiResult.success();
    }

    /**
     * 赛事修改
     * @param contestModel
     * @return
     */
    @PostMapping("editNew")
    public ApiResult editNew(@RequestBody ContestModel contestModel){
        contestService.editNew(contestModel);
        return ApiResult.success();
    }

    /**
     * 已审核通过列表
     * @param eventDynamicsModel
     * @return
     */
    @PostMapping("passContestList")
    public ApiResult passContestList(@RequestBody EventDynamicsModel eventDynamicsModel){
        IPage<Contest> page =  contestService.passContestList(eventDynamicsModel);
        return ApiResult.success(page);
    }


    /**
     * 判断学员所属赛区，组别，返回类别（如有）
     * @param student
     * @return
     */
    @PostMapping("student")
    public ApiResult student(@RequestBody StudentRegistration student){
        StudentToAreaAndGroup studentToAreaAndGroup = contestService.student(student);
        return ApiResult.success(studentToAreaAndGroup);
    }

    /**
     * 查询组别类别
     * @param contest
     * @return
     */
    @PostMapping("cxzblb")
    public ApiResult chaxunzb(@RequestBody Contest contest){
        List<RegistrationGroup> registrationGroups = registrationGroupService.list(new QueryWrapper<RegistrationGroup>()
                .eq("contest_id", contest.getId()));
        if (registrationGroups.size()>0){
            for (RegistrationGroup registrationGroup : registrationGroups) {
                List<GroupCategory> groupCategories = groupCategoryService.list(new QueryWrapper<GroupCategory>()
                        .eq("group_id", registrationGroup.getId()));
                registrationGroup.setGroupCategories(groupCategories);
            }
        }
        return ApiResult.success(registrationGroups);
    }


    /**
     * 杯赛/联赛详情/基础信息
     * @param contest
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody Contest contest){
        Contest cupDetail =  contestService.details(contest.getId());
        return ApiResult.success(cupDetail);
    }
}

