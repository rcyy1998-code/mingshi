package com.yq.ms.controller.contestAndactivity;


import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.contestAndactivity.*;
import com.yq.ms.service.organization.OrganizationService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 * 活动 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/activity")
public class ActivityController {
    @Resource
    ActivityService activityService;
    @Resource
    EnrtyCompetitionModelService enrtyCompetitionModelService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    AttendanceService attendanceService;
    @Resource
    ActivityContestTeacherService activityContestTeacherService;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    UserCollectService userCollectService;
    @Resource
    OrganizationService organizationService;
//    /**
//     * 活动添加编辑
//     * @param activity
//     * @return
//     */
//    @PostMapping("addOrUpdate")
//    public ApiResult addOrUpdate(@RequestBody Activity activity){
//        if (Objects.isNull(activity.getId())){
//        activity.setPositionId(UserThreadLocal.get().getOrganizationId());
//        activity.setExamine(0);
//        }
//        boolean b = activityService.saveOrUpdate(activity);
//        return ApiResult.success(b);
//    }
//
//    /**
//     * 活动详情
//     * @param activity
//     * @return
//     */
//    @PostMapping("detail")
//    public ApiResult detail(@RequestBody Activity activity){
//        Activity one = activityService.getById(activity);
//        EnrtyCompetitionModel enrtyCompetitionModel = enrtyCompetitionModelService.getById(one.getEntryModelId());
//        one.setEntryModelName(enrtyCompetitionModel.getCompetitionName());
//        return ApiResult.success(one);
//    }
//
//    /**
//     *  审核列表
//     * @param vo
//     * @return
//     */
//    @PostMapping("examine")
//    public ApiResult examinePage(@RequestBody PageVo vo){
//        IPage<Activity> page = new Page<>(vo.getPage(), vo.getSize());
//        QueryWrapper<Activity> wrapper = new QueryWrapper<>();
//        if (!"".equals(vo.getLike())&& !Objects.isNull(vo.getLike()))
//            wrapper.like("activity_name",vo.getLike());
//        wrapper.eq("position_id",vo.getOrganizationId());
//        if (!Objects.isNull(vo.getType()))
//            wrapper.in("examine",1,2);
//        else
//            wrapper.eq("examine",0);
//        page = activityService.page(page,wrapper);
//        return ApiResult.success(page);
//    }
//
//    /**
//     *  活动报名列表
//     * @param vo
//     * @return
//     */
//    @PostMapping("entryMessage")
//    public ApiResult entryMessage(@RequestBody EventDynamicsModel vo){
//        IPage<StudentRegistration> page =  activityService.entryMessage(vo);
//        return ApiResult.success(page);
//    }
//
//    /**
//     * 活动报名审核
//     * @param vo
//     * @return
//     */
//    @PostMapping("examineToRegistration")
//    public ApiResult examineToRegistration(@RequestBody StudentRegistration vo){
//        User user = UserThreadLocal.get();
//        vo.setExamineUser(user.getNickname());
//        vo.setExamineDate(new Date());
//        StudentRegistration byId = studentRegistrationService.getById(vo.getId());
//        if (vo.getExamine()==2&&byId.getFeeExamine()==1)
//            vo.setFeeExamine(2);
//        boolean b = studentRegistrationService.saveOrUpdate(vo);
//        return ApiResult.success(b);
//    }
//
//
//
//    /**
//     *  活动签到表
//     * @param model
//     * @return
//     */
//    @PostMapping("activityToAttendance")
//    public ApiResult activityToAttendance(@RequestBody EventDynamicsModel model){
//        IPage<Attendance> page = attendanceService.activityToAttendance(model);
//        return ApiResult.success(page);
//    }
//
//    /**
//     *  活动删除
//     * @param activity
//     * @return
//     */
//    @PostMapping("remove")
//    public ApiResult remove(@RequestBody Activity activity){
//        boolean b = activityService.removeById(activity);
//        return ApiResult.success(b);
//    }


    @PostMapping("xgsActivity")
    public ApiResult xgsActivity(@RequestBody EventDynamicsModel vo){
        User user = UserThreadLocal.get();
        TeacherInformation phone = teacherInformationMapper.selectOne(new QueryWrapper<TeacherInformation>()
                .eq("phone", user.getPhone()).eq("type",1));
        List<ActivityContestTeacher> list = activityContestTeacherService.list(new QueryWrapper<ActivityContestTeacher>()
                .eq("teacher_id", phone.getId()).eq("contest_type", 2));
        if (list.size()>0){
            ArrayList<Activity> activities = new ArrayList<>();
            for (ActivityContestTeacher teacher : list) {
                Activity byId = activityService.getById(teacher.getActivityId());
                if (!Objects.isNull(vo.getLike()) && !byId.getActivityName().contains(vo.getLike()))
                    continue;
                String s1 = DateTimeUtil.getStrDateTime3(byId.getActivityTimeBegin());
                String s2 = DateTimeUtil.getStrDateTime3(byId.getActivityTimeOver());
                String s3 = DateTimeUtil.getStrDateTime3(new Date());
                long begin = Long.parseLong(s1.replace("-", ""));
                long over = Long.parseLong(s2.replace("-", ""));
                long now = Long.parseLong(s3.replace("-", ""));
                if (begin <= now && over >= now)
                    byId.setBeginOrOver(0);
                else
                    byId.setBeginOrOver(1);
                activities.add(byId);
            }
            return ApiResult.success(activities);
        }

        return ApiResult.success();
    }




    /**
     * 活动列表
     * @param vo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        QueryWrapper<Activity> wrapper = new QueryWrapper<>();
        IPage<Activity> page = new Page<>(vo.getPage(), vo.getSize());
        if (!"".equals(vo.getLike())&&!Objects.isNull(vo.getLike()))
            wrapper.like("activity_name",vo.getLike());
        wrapper.eq("position_id",vo.getParentId());
        wrapper.eq("examine",1);
        page = activityService.page(page, wrapper);
        for (Activity record : page.getRecords()) {
            UserCollect one = userCollectService.getOne(new QueryWrapper<UserCollect>().eq("other_id", record.getId())
                    .eq("user_id", UserThreadLocal.get().getId()));
            if (Objects.isNull(one))
                record.setIsSC(0);
            else
                record.setIsSC(1);
            long count = studentRegistrationService.count(new QueryWrapper<StudentRegistration>()
                    .eq("activity_id", record.getId()));
            record.setEntryNum(count);
        }
        return ApiResult.success(page);
    }

    /**
     * 活动报名
     * @param studentRegistration
     * @return
     */
    @PostMapping("entryModel")
    public ApiResult entryModel(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        Map map = studentRegistrationService.entryModel(studentRegistration);
        return ApiResult.success(map);
    }

    /**
     * 活动签到
     * @param attendance
     * @return
     */
    @PostMapping("attendance")
    public ApiResult attendance(@RequestBody Attendance attendance){
        attendance.setAttendanceTime(new Date());
        attendance.setType(2);
        boolean b = attendanceService.saveOrUpdate(attendance);
        return ApiResult.success(b);
    }

    /**
     * 活动详情
     * @param activity
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody Activity activity){
        User user = UserThreadLocal.get();
        Activity byId = activityService.getById(activity);
        EnrtyCompetitionModel enrtyCompetitionModel = enrtyCompetitionModelService.getById(byId.getEntryModelId());
        Organization organization = organizationService.getById(byId.getPositionId());
        byId.setOrganName(organization.getName());
        String sss = "["+enrtyCompetitionModel.getForm()+"]";
        String formZi = "["+enrtyCompetitionModel.getFormZi()+"]";
        //List<SysDic> sysDics = (List<SysDic>)JSONArray.parse(sss);
        List<SysDic> sysDics = JSONObject.parseArray(sss,SysDic.class);
//            JSONArray jsonArray = JSONObject.parseArray(sss);
        List<SysDicData> sysDicDataList =JSONObject.parseArray(formZi,SysDicData.class);
        //List<SysDicData> sysDicDataList =  (List<SysDicData>)JSONArray.parse(formZi);
        if (sysDicDataList.size()>0){
            for (SysDic sysDic : sysDics) {
                ArrayList<SysDicData> sysDicData1 = new ArrayList<>();
                for (SysDicData sysDicData : sysDicDataList) {
                    if (sysDicData.getDicId().equals(sysDic.getId()))
                        sysDicData1.add(sysDicData);
                }
                sysDic.setChildren(sysDicData1);
            }
        }
        //List<SysDic> sysDics =  JSONObject.parseArray(record.getForm(),SysDic.class);
        byId.setModels(sysDics);

        UserCollect userCollect = userCollectService.getOne(new QueryWrapper<UserCollect>()
                .eq("other_id", byId.getId()).eq("user_id", user.getId()));
        if (Objects.isNull(userCollect))
            byId.setIsSC(0);
        else
            byId.setIsSC(1);

        //List<SysDic> sysDics = (List<SysDic>) JSONArray.parse(sss);
        //List<SysDic> collect = sysDics.stream().sorted(Comparator.comparing(SysDic::getModelSort)).collect(Collectors.toList());
        //byId.setModels(sysDics);
        return ApiResult.success(byId);
    }

    /**
     * 我的活动
     * @param model
     * @return
     */
    @PostMapping("myActivity")
    public ApiResult myActivity(@RequestBody EventDynamicsModel model){
        IPage<Activity> page =  activityService.myActivity(model);
        return ApiResult.success(page);
    }

    /**
     * 申请退费
     * @param studentRegistration
     * @return
     */
    @PostMapping("applyRefund")
    public ApiResult applyRefund(@RequestBody StudentRegistration studentRegistration){
        studentRegistration.setId(studentRegistration.getContestFormId());
        studentRegistration.setFeeExamine(2);
        studentRegistration.setApplyRefundDate(new Date());
        boolean b = studentRegistrationService.updateById(studentRegistration);
        return ApiResult.success(b);
    }

    /**
     * 活动报名表详情
     * @param contestResult
     * @return
     */
    @PostMapping("activity-registration-detail")
    public ApiResult activityRegistrationDetail(@RequestBody ContestResult contestResult){
        StudentRegistration one = studentRegistrationService.activityRegistrationDetail(contestResult.getContestFormId());
        return  ApiResult.success(one);
    }


    /**
     * 报名表再次提交
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("updateOnceActivity")
    public ApiResult updateOnceActivity(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        studentRegistrationService.updateOnceActivity(studentRegistration);
        return  ApiResult.success();
    }

}

