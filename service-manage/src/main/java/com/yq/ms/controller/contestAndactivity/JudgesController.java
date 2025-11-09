package com.yq.ms.controller.contestAndactivity;


import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.*;
import com.yq.ms.service.permission.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 评委打分创建表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/judges")
public class JudgesController {

    @Resource
    JudgesService judgesService;
    @Resource
    ExaminationRoomService examinationRoomService;
    @Resource
    ContestService contestService;
    @Resource
    RegistrationGroupService registrationGroupService;
    @Resource
    GroupCategoryService groupCategoryService;
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;
    @Resource
    UserService userService;
    @Resource
    MathesService mathesService;
    /**
     *评委打分设置
     * @param judges
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody Judges judges){

        judgesService.saveOrUpdate(judges);
        if (judges.getExaminationRooms().size()>0){
            for (ExaminationRoom examinationRoom : judges.getExaminationRooms()) {
                if (!Objects.isNull(examinationRoom.getId())){
                    String str = examinationRoom.getIds().toString();
                    String replace = str.replace("[", "");
                    String replace1 = replace.replace("]", "");
                    examinationRoom.setJudgeId(replace1);
                    examinationRoomService.saveOrUpdate(examinationRoom);
                    continue;
                }
                examinationRoom.setJudgesSetId(judges.getId());
                String str = examinationRoom.getIds().toString();
                String replace = str.replace("[", "");
                String replace1 = replace.replace("]", "");
                examinationRoom.setJudgeId(replace1);
                examinationRoom.setContestExtendId(judges.getContestExtendId());
                examinationRoomService.saveOrUpdate(examinationRoom);
            }
        }
        return ApiResult.success();
    }

    /**
     * 编辑
     * @param judges
     * @return
     */
    @PostMapping("update")
    public ApiResult update(@RequestBody Judges judges){
        if (!Objects.isNull(judges.getRegistrationGroupId())) {
            Judges byId = judgesService.getById(judges.getId());
            List<Judges> list = judgesService.list(new QueryWrapper<Judges>()
                    .eq("registration_group_id", judges.getRegistrationGroupId()));
            List<GroupCategory> list1 = groupCategoryService.list(new QueryWrapper<GroupCategory>()
                    .eq("group_id", judges.getRegistrationGroupId()));
            if (list.size() < 1) {
            } else {
                for (Judges judges1 : list) {
                    if (list1.size()<1&&judges1.getId()!=judges.getId())
                        throw new MyException("编辑的组别重复，请修改后重试！！！");
                    if (list1.size()>0){
                        if (judges1.getId()!=judges.getId()&&judges1.getRegistrationGroupTypeId()==judges1.getRegistrationGroupTypeId())
                            throw new MyException("编辑的类别重复，请修改后重试！！！");
                    }
                }

            }
        }
        boolean b = judgesService.updateById(judges);
        return ApiResult.success(b);
    }

    /**
     * 删除
     * @param judges
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody Judges judges){
        Judges one = judgesService.getById(judges);
        List<ExaminationRoom> list = examinationRoomService.list(new QueryWrapper<ExaminationRoom>()
                .eq("judges_set_id", judges.getId()));
        boolean b = judgesService.removeById(one);
        if (list.size()>0)
        examinationRoomService.removeBatchByIds(list);
        return ApiResult.success(b);
    }

    /**
     * 详情
     * @param judges
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody Judges judges){
        Judges one = judgesService.getById(judges);
        Contest contest = contestService.getById(one.getContestId());
        RegistrationCompetitionPoint point = registrationCompetitionPointService.getById(one.getContestExtendId());
        RegistrationGroup byId = registrationGroupService.getById(one.getRegistrationGroupId());
        one.setGroupName(byId.getGroupName());
        if (!Objects.isNull(one.getRegistrationGroupTypeId())){
            GroupCategory byId1 = groupCategoryService.getById(one.getRegistrationGroupTypeId());
            one.setCategoryName(byId1.getCategoryName());
        }
        one.setContestName(contest.getContestName());
        one.setPointName(point.getPointName());
        List<ExaminationRoom> list = examinationRoomService.list(new QueryWrapper<ExaminationRoom>()
                .eq("contest_extend_id", one.getContestExtendId()));
        if (list.size()>0){
            for (ExaminationRoom examinationRoom : list) {
                String judgeId = examinationRoom.getJudgeId();
                String str = "["+judgeId+"]";
                List<Long> ids = (List<Long>)JSONArray.parse(str);
                if (ids.size()>0){
                    List<User> users =  new ArrayList<>();
                    for (Long id : ids) {
                        User byId1 = userService.getById(id);
                        users.add(byId1);
                    }
                    examinationRoom.setUsers(users);
                }
            }
        }
        one.setExaminationRooms(list);
        return ApiResult.success(one);
    }

    /**
     * 杯赛列表
     * @param model
     * @return
     */
    @PostMapping("page-cup")
    public ApiResult pageCup(@RequestBody EventDynamicsModel model){
        IPage<Judges> page =  judgesService.pageCup(model);
        return ApiResult.success(page);
    }

    /**
     * 联赛和关联赛事
     * @param model
     * @return
     */
    @PostMapping("page-association")
    public ApiResult association(@RequestBody EventDynamicsModel model){
        IPage<Contest> page = new Page<>(model.getPage(), model.getSize());
        QueryWrapper<Contest> wrapper = new QueryWrapper<>();
        wrapper.eq("contest_type", 1);
        wrapper.isNull("examine");
        wrapper.orderByDesc("create_time");
        if (!Objects.isNull(model.getContestName())&&!"".equals(model.getContestName()))
            wrapper.like("contest_name",model.getContestName());
        page = contestService.page(page,wrapper);
        if (page.getRecords().size()>0){
            for (Contest record : page.getRecords()) {
                List<Contest> contests = contestService.list(new QueryWrapper<Contest>().eq("parent_id", record.getId()));
                record.setZfl(contests);
            }
        }
        return ApiResult.success(page);
    }

    @PostMapping("list")
    public ApiResult list(@RequestBody EventDynamicsModel judges){
//        Page<Judges> page = new Page<>(judges.getPage(), judges.getSize());
//        QueryWrapper<Judges> wrapper = new QueryWrapper<>();
//        wrapper.eq("position_id",judges.getPositionId());
//        if (!Objects.isNull(judges.getContestType())){
//            wrapper.eq("contest_type",judges.getContestType());
//        }
        Page<Judges> page = judgesService.selpage(judges);
//        page = judgesService.page(page,wrapper);
        //List<Judges> list = judgesService.list(wrapper);
        if (page.getRecords().size()>0){
            for (Judges judges1 : page.getRecords()) {
                Contest byId = contestService.getById(judges1.getContestId());
                if (judges.getContestType()==1){
                    Contest byId1 = contestService.getById(byId.getParentId());
                    judges1.setOneContestId(byId1.getId());

                }
                judges1.setContestName(byId.getContestName());
                RegistrationCompetitionPoint byId1 = registrationCompetitionPointService.getById(judges1.getContestExtendId());
                judges1.setPointName(byId1.getPointName());
                RegistrationGroup byId2 = registrationGroupService.getById(judges1.getRegistrationGroupId());
                judges1.setRegistrationGroupName(byId2.getGroupName());
                if (!Objects.isNull(judges1.getRegistrationGroupTypeId())) {
                    GroupCategory byId3 = groupCategoryService.getById(judges1.getRegistrationGroupTypeId());
                    judges1.setRegistrationGroupTypeName(byId3.getCategoryName());
                }
                Mathes byId3 = mathesService.getById(judges1.getScoringMethodId());
                judges1.setMathName(byId3.getFormula());
            }

            for (Judges judges1 : page.getRecords()) {
                List<ExaminationRoom> list = examinationRoomService.list(new QueryWrapper<ExaminationRoom>()
                        .eq("judges_set_id", judges1.getId()));
                if (list.size()>0) {
                    for (ExaminationRoom examinationRoom : list) {
                        String judgeId = examinationRoom.getJudgeId();
                        String str = "[" + judgeId + "]";
                        List<Long> ids = (List<Long>) JSONArray.parse(str);
                        if (ids.size() > 0) {
                            List<User> users = new ArrayList<>();
                            for (Long id : ids) {
                                User byId1 = userService.getById(id);
                                users.add(byId1);
                            }
                            examinationRoom.setUsers(users);
                        }
                    }
                    judges1.setExaminationRooms(list);
                }
            }
        }

        return ApiResult.success(page);
    }



}

