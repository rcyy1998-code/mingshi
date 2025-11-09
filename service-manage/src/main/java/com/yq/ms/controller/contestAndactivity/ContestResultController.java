package com.yq.ms.controller.contestAndactivity;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 赛事结果表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-15
 */
@RestController
@RequestMapping("/contestResult")
public class ContestResultController {
    @Resource
    ContestResultService contestResultService;
    @Resource
    MessageService messageService;
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    AttendanceInstallService attendanceInstallService;
    @Resource
    AttendanceService attendanceService;
    @Resource
    MessageConfirmService messageConfirmService;
    @Resource
    ContestService contestService;
    /**
     * 批量晋级/再次晋级
     * @param contestResult
     * @return
     */
    @PostMapping("add")
    public ApiResult add(@RequestBody List<ContestResult> contestResult){
        ContestResult byId = contestResultService.getById(contestResult.get(0).getId());
        StudentRegistration byId1 = studentRegistrationService.getById(byId.getContestFormId());
        Contest byId4 = contestService.getById(byId1.getContestId());
        Message one = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", byId.getContestExtendId()));
        if (!Objects.isNull(one))
        contestResult.stream().forEach(contestResult1 -> contestResult1.setNotification(1));
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", byId1.getContestId()).orderByAsc("create_time"));
        if (byId.getContestExtendId().equals(points.get(points.size()-1).getId())){
            for (ContestResult result : contestResult) {
                ContestResult byId2 = contestResultService.getById(result.getId());
                result.setContestOver(1);
                result.setState(1);
                StudentRegistration studentRegistration = studentRegistrationService.getById(byId2.getContestFormId());
                Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(points.size()-1).getId()));
                if (!Objects.isNull(message)) {
                    MessageConfirm messageConfirm = new MessageConfirm();
                    messageConfirm.setContestId(byId1.getContestId());
                    messageConfirm.setContestExtendId(points.get(points.size()-1).getId());
                    messageConfirm.setContestFormId(studentRegistration.getId());
                    messageConfirm.setConteName(byId4.getContestName());
                    messageConfirm.setCreateUserId(studentRegistration.getCreateUserId());
                    messageConfirm.setIsConfirm(0);
                    messageConfirmService.saveOrUpdate(messageConfirm);
                }
            }
            boolean b = contestResultService.saveOrUpdateBatch(contestResult);
            return ApiResult.success();
        }
        //boolean b = contestResultService.saveOrUpdateBatch(contestResult);

        for (int i =1;i<points.size();i++){
            if (points.get(i).getId().equals(byId.getContestExtendId())&&i<points.size()-1){
                for (ContestResult result : contestResult) {
                    ContestResult contestResult1 = contestResultService.getById(result.getId());
                    ContestResult one1 = contestResultService.getOne(new QueryWrapper<ContestResult>()
                            .eq("contest_form_id", contestResult1.getContestFormId())
                            .eq("contest_extend_id", points.get(i + 1).getId()));
                    if (!Objects.isNull(one1)){
                        StudentRegistration studentRegistration = studentRegistrationService.getById(contestResult1.getContestFormId());
                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(i).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId1.getContestId());
                            messageConfirm.setContestExtendId(points.get(i).getId());
                            messageConfirm.setContestFormId(contestResult1.getContestFormId());
                            messageConfirm.setConteName(byId4.getContestName());
                            messageConfirm.setCreateUserId(studentRegistration.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }
                    }else {
                        StudentRegistration studentRegistration = studentRegistrationService.getById(contestResult1.getContestFormId());
                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(i).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId1.getContestId());
                            messageConfirm.setContestExtendId(points.get(i).getId());
                            messageConfirm.setContestFormId(contestResult1.getContestFormId());
                            messageConfirm.setConteName(byId4.getContestName());
                            messageConfirm.setCreateUserId(studentRegistration.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }
                        ContestResult byId2 = contestResultService.getById(result);
                        byId2.setState(1);
                        contestResultService.saveOrUpdate(byId2);
                        StudentRegistration byId3 = studentRegistrationService.getById(byId2.getContestFormId());
                        QueryWrapper wrapper = new QueryWrapper<AttendanceInstall>();
                        wrapper.eq("contest_extend_id", points.get(i + 1).getId());
                        wrapper.eq("registration_group_id", byId3.getRegistrationGroupId());
                        if (!Objects.isNull(byId3.getRegistrationGroupTypeId()))
                            wrapper.eq("registration_group_type_id", byId3.getRegistrationGroupTypeId());
                        AttendanceInstall ones = attendanceInstallService.getOne(wrapper);
                        if (!Objects.isNull(ones))
                            insertAttendance(byId3, points.get(i + 1).getId(), byId3.getRegistrationGroupId(), byId3.getRegistrationGroupTypeId());
                        ContestResult contestResults = new ContestResult();
                        contestResults.setContestExtendId(points.get(i + 1).getId());
                        contestResults.setState(0);
                        contestResults.setContestId(contestResult1.getContestId());
                        contestResults.setContestFormId(contestResult1.getContestFormId());
                        contestResultService.saveOrUpdate(contestResults);
                    }
                }
                break;
            }

        }
        return ApiResult.success();
    }

    /**
     * 赛事结果列表
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody EventDynamicsModel model){
        IPage<AttendanceModel> page = contestResultService.pageToResult(model);
        return ApiResult.success(page);
    }


    /**
     * 签到表创建
     * @param registration
     * @param id
     */
    public void insertAttendance(StudentRegistration registration,Long id,Long registrationGroupId,Long registrationGroupTypeId ){
        Attendance attendance = new Attendance();
        attendance.setIsAttendance(0);
        attendance.setRegistrationGroupId(registrationGroupId);
        attendance.setRegistrationGroupTypeId(registrationGroupTypeId);
        attendance.setContestExtendId(id);
        attendance.setContestId(registration.getContestId());
        attendance.setContentFormId(registration.getId());
        attendanceService.save(attendance);
    }

    /**
     * 淘汰
     * @param result
     * @return
     */
    @PostMapping("eliminate")
    public ApiResult eliminate(@RequestBody ContestResult result){
        ContestResult byId = contestResultService.getById(result);
        result.setState(2);
        result.setContestOver(0);
        List<ContestResult> contestFormId = contestResultService.list(new QueryWrapper<ContestResult>()
                .eq("contest_form_id", byId.getContestFormId()));
        for (ContestResult contestResult : contestFormId) {
            if (byId.getCreateTime().before(contestResult.getCreateTime())) {
                contestResultService.removeById(contestResult);
                QueryWrapper<Attendance> eq = new QueryWrapper<Attendance>()
                        .eq("contest_extend_id", contestResult.getContestExtendId())
                        .eq("content_form_id", contestResult.getContestFormId());
                if (!Objects.isNull(eq))
                attendanceService.remove(eq);
            }
        }
        contestResultService.saveOrUpdate(result);
        return ApiResult.success();
    }

    /**
     * 赛事结果导出
     * @param model
     * @return
     */
    @PostMapping("excel")
    public void excel(@RequestBody EventDynamicsModel model){
        contestResultService.excel(model);
    }
}

