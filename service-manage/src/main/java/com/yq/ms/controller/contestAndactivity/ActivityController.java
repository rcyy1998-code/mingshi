package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.AttendanceService;
import com.yq.ms.service.contestAndactivity.EnrtyCompetitionModelService;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Objects;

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
    /**
     * 活动添加编辑
     * @param activity
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody Activity activity){
        if (Objects.isNull(activity.getId())){
        activity.setPositionId(UserThreadLocal.get().getOrganizationId());
        activity.setExamine(0);
        }
        boolean b = activityService.saveOrUpdate(activity);
        return ApiResult.success(b);
    }

    /**
     * 活动详情
     * @param activity
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody Activity activity){
        Activity one = activityService.getById(activity);
        EnrtyCompetitionModel enrtyCompetitionModel = enrtyCompetitionModelService.getById(one.getEntryModelId());
        one.setEntryModelName(enrtyCompetitionModel.getCompetitionName());
        return ApiResult.success(one);
    }

    /**
     *  审核列表
     * @param vo
     * @return
     */
    @PostMapping("examine")
    public ApiResult examinePage(@RequestBody PageVo vo){
        IPage<Activity> page = new Page<>(vo.getPage(), vo.getSize());
        QueryWrapper<Activity> wrapper = new QueryWrapper<>();
        if (!"".equals(vo.getLike())&& !Objects.isNull(vo.getLike()))
            wrapper.like("activity_name",vo.getLike());
        wrapper.eq("position_id",vo.getOrganizationId());
        if (!Objects.isNull(vo.getType()))
            wrapper.in("examine",1,2);
        else
            wrapper.eq("examine",0);
        page = activityService.page(page,wrapper);
        if (!page.getRecords().isEmpty()){
            for (Activity record : page.getRecords()) {
                long count = studentRegistrationService.count(new QueryWrapper<StudentRegistration>()
                        .eq("activity_id", record.getId())
                        .eq("examine",1));
                record.setEnrollment(count);
            }


        }

        return ApiResult.success(page);
    }

    /**
     *  活动报名列表
     * @param vo
     * @return
     */
    @PostMapping("entryMessage")
    public ApiResult entryMessage(@RequestBody EventDynamicsModel vo){
        IPage<StudentRegistration> page =  activityService.entryMessage(vo);
        return ApiResult.success(page);
    }

    /**
     * 活动报名审核
     * @param vo
     * @return
     */
    @PostMapping("examineToRegistration")
    public ApiResult examineToRegistration(@RequestBody StudentRegistration vo){
        User user = UserThreadLocal.get();
        vo.setExamineUser(user.getNickname());
        vo.setExamineDate(new Date());
        StudentRegistration byId = studentRegistrationService.getById(vo.getId());
        if (vo.getExamine()==2&&!Objects.isNull(byId.getFeeExamine())&&byId.getFeeExamine()==1) {
            vo.setFeeExamine(2);
            //vo.setRefundDate(new Date());
            vo.setApplyRefundDate(new Date());
            vo.setApplyRefundResult("信息审核拒绝后申请退款");
        }
        if (vo.getExamine()==1){
            Attendance attendance = new Attendance();
            attendance.setIsAttendance(0);
            attendance.setActivityId(byId.getActivityId());
            attendance.setType(2);
            attendance.setContentFormId(byId.getId());
            attendanceService.saveOrUpdate(attendance);
        }
        boolean b = studentRegistrationService.saveOrUpdate(vo);
        return ApiResult.success(b);
    }

    /**
     * 活动报名表详情
     * @param vo
     * @return
     */
    @PostMapping("detailToRegistration")
    public ApiResult detailToRegistration(@RequestBody StudentRegistration vo){
        StudentRegistration registration =  studentRegistrationService.detailToRegistration(vo.getId());
        return ApiResult.success(registration);
    }

    /**
     *  活动签到表
     * @param model
     * @return
     */
    @PostMapping("activityToAttendance")
    public ApiResult activityToAttendance(@RequestBody EventDynamicsModel model){
        IPage<Attendance> page = attendanceService.activityToAttendance(model);
        return ApiResult.success(page);
    }

    /**
     *  活动删除
     * @param activity
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody Activity activity){
        boolean b = activityService.removeById(activity);
        return ApiResult.success(b);
    }

    /**
     * 报名详情
     * @param vo
     * @return
     */
    @PostMapping("entryMessageDetail")
    public ApiResult entryMessageDetail(@RequestBody EventDynamicsModel vo){
        StudentRegistration studentRegistration=  activityService.entryMessageDetail(vo);
        return ApiResult.success(studentRegistration);
    }

}

