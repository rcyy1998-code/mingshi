package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;

/**
 * <p>
 * 报名赛点 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/registrationCompetitionPoint")
public class RegistrationCompetitionPointController {
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    ContestService contestService;
    @Resource
    ContestResultService contestResultService;
    @Resource
    AttendanceService attendanceService;
    @Resource
    AttendanceInstallService attendanceInstallService;
    @Resource
    JudgesService judgesService;
    @Resource
    MessageService messageService;
    @Resource
    MessageConfirmService messageConfirmService;
    /**
     * 报名赛点新增修改
     * @param point
     * @return
     */
    @PostMapping("addOrUpdate")
    public ApiResult addOrUpdate(@RequestBody RegistrationCompetitionPoint point){
        boolean b = registrationCompetitionPointService.saveOrUpdate(point);
        return ApiResult.success(b);
    }

    /**
     * 删除
     * @param point
     * @return
     */
    @PostMapping("remove")
    public ApiResult remove(@RequestBody RegistrationCompetitionPoint point){
        boolean b = registrationCompetitionPointService.removeById(point);
        return ApiResult.success(b);
    }

    /**
     *  查询赛事下面的赛点
     * @param vo
     * @return
     */
    @PostMapping("page")
    public ApiResult page(@RequestBody PageVo vo){
        List<RegistrationCompetitionPoint> list = registrationCompetitionPointService.list(
                new QueryWrapper<RegistrationCompetitionPoint>()
                        .eq("contest_id",vo.getId())
                        .orderByAsc("create_time")
        );
        for (RegistrationCompetitionPoint registrationCompetitionPoint : list) {
            AttendanceInstall contest_extend_id = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                    .eq("contest_extend_id", registrationCompetitionPoint.getId()));
            if (Objects.isNull(contest_extend_id))
                registrationCompetitionPoint.setShowQD(0);
            else
                registrationCompetitionPoint.setShowQD(1);
            List<Judges> judges = judgesService.list(new QueryWrapper<Judges>()
                    .eq("contest_extend_id", registrationCompetitionPoint.getId()));
            if (judges.isEmpty())
                registrationCompetitionPoint.setShowDF(0);
            else
                registrationCompetitionPoint.setShowDF(1);
        }
        return ApiResult.success(list);
    }
    /**
     * 赛点报名学员审核列表
     * @param vo
     * @return
     */
    @PostMapping("pageExamine")
    public ApiResult pageExamine(@RequestBody EventDynamicsModel vo){
        IPage<StudentRegistration> page = registrationCompetitionPointService.pageExamine(vo);
        return ApiResult.success(page);
    }

    /**
     * 未通过学员列表
     * @param vo
     * @return
     */
    @PostMapping("pageExamineRefuse")
    public ApiResult pageExamineRefuse(@RequestBody EventDynamicsModel vo){
        IPage<StudentRegistration> page = registrationCompetitionPointService.pageExamineRefuse(vo);
        return ApiResult.success(page);
    }

    /**
     * 审核/批量审核
     * @param studentRegistration
     * @return
     */
    @PostMapping("examine")
    public ApiResult examines(@RequestBody List<StudentRegistration> studentRegistration){
        for (StudentRegistration registration : studentRegistration) {
            StudentRegistration byId = studentRegistrationService.getById(registration);
            if (byId.getIsMustUpdate()==0&&byId.getIsWorks()==0)
                throw new  MyException("请等用户上传完作品在进行审核！！！");
        }
        StudentRegistration registration2 = studentRegistration.get(0);
        StudentRegistration registration1 = studentRegistrationService.getById(registration2.getId());
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", registration1.getContestId()).orderByAsc("create_time"));
        User user = UserThreadLocal.get();
        if(!Objects.isNull(registration1.getExamine())){
            for (StudentRegistration registration : studentRegistration) {
                registration.setExamineDate(new Date());
                registration.setExamineUser(user.getNickname());
            }
        }
        if(!Objects.isNull(registration1.getWorksExamine())){
            for (StudentRegistration registration : studentRegistration) {
                StudentRegistration byId = studentRegistrationService.getById(registration);
                if (!Objects.isNull(byId.getIsWorks())&&byId.getIsWorks()==0){
                    registration.setWorksExamine(0);
                    continue;
                }
                registration.setWorksExamineDate(new Date());
                registration.setWorksExamineUser(user.getNickname());
            }
        }
        if (!Objects.isNull(registration2.getWorksExamine())&&!Objects.isNull(registration2.getExamine())
        &&registration2.getWorksExamine()==1&&registration2.getExamine()==1){
            for (StudentRegistration registration : studentRegistration) {
                StudentRegistration byId = studentRegistrationService.getById(registration);
                Contest contest = contestService.getById(byId.getContestId());
                ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                        .eq("contest_form_id", registration.getId()));
                AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_extend_id", points.get(1).getId())
                        .eq("registration_group_id", byId.getRegistrationGroupId())
                        .eq("registration_group_type_id", byId.getRegistrationGroupTypeId()));
                if (!Objects.isNull(one))
                    insertAttendance(byId,points.get(1).getId(),byId.getRegistrationGroupId(),byId.getRegistrationGroupTypeId());
                contestResultService.updateById(resultServiceOne);
                ContestResult contestResult = new ContestResult();
                contestResult.setContestExtendId(points.get(1).getId());
                contestResult.setState(0);
                contestResult.setContestId(byId.getContestId());
                contestResult.setContestFormId(registration.getId());
                contestResultService.saveOrUpdate(contestResult);

                Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                if (!Objects.isNull(message)) {
                    MessageConfirm messageConfirm = new MessageConfirm();
                    messageConfirm.setContestId(byId.getContestId());
                    messageConfirm.setContestExtendId(points.get(0).getId());
                    messageConfirm.setContestFormId(byId.getId());
                    messageConfirm.setConteName(contest.getContestName());
                    messageConfirm.setCreateUserId(byId.getCreateUserId());
                    messageConfirm.setIsConfirm(0);
                    messageConfirmService.saveOrUpdate(messageConfirm);
                }
            }
            boolean b = studentRegistrationService.updateBatchById(studentRegistration);
            return ApiResult.success();
        }

        if (!Objects.isNull(studentRegistration.get(0).getExamine())&&studentRegistration.get(0).getExamine()==1){
            for (StudentRegistration registration : studentRegistration) {
                StudentRegistration byId = studentRegistrationService.getById(registration);
                Contest contest = contestService.getById(byId.getContestId());
                if (!Objects.isNull(contest.getIsUpload())&&contest.getIsUpload()==1){
                    if (byId.getIsFee()==0){
                        ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", points.get(1).getId())
                                .eq("registration_group_id", byId.getRegistrationGroupId())
                                .eq("registration_group_type_id", byId.getRegistrationGroupTypeId()));
                        if (!Objects.isNull(one))
                            insertAttendance(byId,points.get(1).getId(),byId.getRegistrationGroupId(),byId.getRegistrationGroupTypeId());
                        contestResultService.updateById(resultServiceOne);
                        ContestResult contestResult = new ContestResult();
                        contestResult.setContestExtendId(points.get(1).getId());
                        contestResult.setState(0);
                        contestResult.setContestId(byId.getContestId());
                        contestResult.setContestFormId(registration.getId());
                        contestResultService.saveOrUpdate(contestResult);

                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId.getContestId());
                            messageConfirm.setContestExtendId(points.get(0).getId());
                            messageConfirm.setContestFormId(byId.getId());
                            messageConfirm.setConteName(contest.getContestName());
                            messageConfirm.setCreateUserId(byId.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }


                    }else if (byId.getFeeExamine()==1){
                        ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", points.get(1).getId())
                                .eq("registration_group_id", byId.getRegistrationGroupId())
                                .eq("registration_group_type_id", byId.getRegistrationGroupTypeId()));
                        if (!Objects.isNull(one))
                            insertAttendance(byId,points.get(1).getId(),byId.getRegistrationGroupId(),byId.getRegistrationGroupTypeId());
                        contestResultService.updateById(resultServiceOne);
                        ContestResult contestResult = new ContestResult();
                        contestResult.setContestExtendId(points.get(1).getId());
                        contestResult.setState(0);
                        contestResult.setContestId(byId.getContestId());
                        contestResult.setContestFormId(registration.getId());
                        contestResultService.saveOrUpdate(contestResult);

                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId.getContestId());
                            messageConfirm.setContestExtendId(points.get(0).getId());
                            messageConfirm.setContestFormId(byId.getId());
                            messageConfirm.setConteName(contest.getContestName());
                            messageConfirm.setCreateUserId(byId.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }
                    }
                }else if (!Objects.isNull(contest.getIsUpload())&&contest.getIsUpload()==0){
                    if (!Objects.isNull(byId.getWorksExamine())&&byId.getIsFee()==0&&byId.getWorksExamine()==1){
                        ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", points.get(1).getId())
                                .eq("registration_group_id", byId.getRegistrationGroupId())
                                .eq("registration_group_type_id", byId.getRegistrationGroupTypeId()));
                        if (!Objects.isNull(one))
                            insertAttendance(byId,points.get(1).getId(),byId.getRegistrationGroupId(),byId.getRegistrationGroupTypeId());
                        contestResultService.updateById(resultServiceOne);
                        ContestResult contestResult = new ContestResult();
                        contestResult.setContestExtendId(points.get(1).getId());
                        contestResult.setState(0);
                        contestResult.setContestId(byId.getContestId());
                        contestResult.setContestFormId(registration.getId());
                        contestResultService.saveOrUpdate(contestResult);

                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId.getContestId());
                            messageConfirm.setContestExtendId(points.get(0).getId());
                            messageConfirm.setContestFormId(byId.getId());
                            messageConfirm.setConteName(contest.getContestName());
                            messageConfirm.setCreateUserId(byId.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }
                    }else if (!Objects.isNull(byId.getFeeExamine())&&byId.getFeeExamine()==1&&byId.getWorksExamine()==1){
                        ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", points.get(1).getId())
                                .eq("registration_group_id", byId.getRegistrationGroupId())
                                .eq("registration_group_type_id", byId.getRegistrationGroupTypeId()));
                        if (!Objects.isNull(one))
                            insertAttendance(byId,points.get(1).getId(),byId.getRegistrationGroupId(),byId.getRegistrationGroupTypeId());
                        contestResultService.updateById(resultServiceOne);
                        ContestResult contestResult = new ContestResult();
                        contestResult.setContestExtendId(points.get(1).getId());
                        contestResult.setState(0);
                        contestResult.setContestId(byId.getContestId());
                        contestResult.setContestFormId(registration.getId());
                        contestResultService.saveOrUpdate(contestResult);

                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId.getContestId());
                            messageConfirm.setContestExtendId(points.get(0).getId());
                            messageConfirm.setContestFormId(byId.getId());
                            messageConfirm.setConteName(contest.getContestName());
                            messageConfirm.setCreateUserId(byId.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }
                    }
                }
            }
            boolean b = studentRegistrationService.updateBatchById(studentRegistration);
            return ApiResult.success();
        }
        StudentRegistration byId2 = studentRegistrationService.getById(registration1);
        Contest byId = contestService.getById(byId2.getContestId());
        if (!Objects.isNull(byId.getIsUpload())&&byId.getIsUpload()==0){
            if (!Objects.isNull(studentRegistration.get(0).getExamine())){
            }
            else if (!Objects.isNull(byId.getIsFee())&&byId.getIsFee()==0){
                for (StudentRegistration registration : studentRegistration) {
                    StudentRegistration byId1 = studentRegistrationService.getById(registration);
                    if (!Objects.isNull(registration.getWorksExamine())&&registration.getWorksExamine()==1&&byId1.getExamine()==1){
                        ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        resultServiceOne.setIsFinish(1);
                        AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", points.get(1).getId())
                                .eq("registration_group_id", byId1.getRegistrationGroupId())
                                .eq("registration_group_type_id", byId1.getRegistrationGroupTypeId()));
                        if (!Objects.isNull(one))
                        insertAttendance(byId1,points.get(1).getId(),byId1.getRegistrationGroupId(),byId1.getRegistrationGroupTypeId());
                        contestResultService.updateById(resultServiceOne);
                        ContestResult contestResult = new ContestResult();
                        contestResult.setContestExtendId(points.get(1).getId());
                        contestResult.setState(0);
                        contestResult.setContestId(byId1.getContestId());
                        contestResult.setContestFormId(registration.getId());
                        contestResultService.saveOrUpdate(contestResult);
                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId1.getContestId());
                            messageConfirm.setContestExtendId(points.get(0).getId());
                            messageConfirm.setContestFormId(byId2.getId());
                            messageConfirm.setConteName(byId.getContestName());
                            messageConfirm.setCreateUserId(byId2.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }
                    }
                }
            }
            else if (!Objects.isNull(byId.getIsFee())&&byId.getIsFee()==1){
                for (StudentRegistration registration : studentRegistration) {
                    if (!Objects.isNull(registration.getWorksExamine())&&registration.getWorksExamine()==1){
                        StudentRegistration byId1 = studentRegistrationService.getById(registration.getId());
                        if (byId1.getFeeExamine()==1&&byId1.getExamine()==1){
                            ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                    .eq("contest_form_id", registration.getId()));
                            resultServiceOne.setIsFinish(1);
                            contestResultService.updateById(resultServiceOne);

                            AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                    .eq("contest_extend_id", points.get(1).getId())
                                    .eq("registration_group_id", byId1.getRegistrationGroupId())
                                    .eq("registration_group_type_id", byId1.getRegistrationGroupTypeId()));
                            if (!Objects.isNull(one))
                                insertAttendance(byId1,points.get(1).getId(),byId1.getRegistrationGroupId(),byId1.getRegistrationGroupTypeId());
                            contestResultService.updateById(resultServiceOne);
                            ContestResult contestResult = new ContestResult();
                            contestResult.setContestExtendId(points.get(1).getId());
                            contestResult.setState(0);
                            contestResult.setContestId(byId1.getContestId());
                            contestResult.setContestFormId(registration.getId());
                            contestResultService.saveOrUpdate(contestResult);
                            Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                            if (!Objects.isNull(message)) {
                                MessageConfirm messageConfirm = new MessageConfirm();
                                messageConfirm.setContestId(byId1.getContestId());
                                messageConfirm.setContestExtendId(points.get(0).getId());
                                messageConfirm.setContestFormId(byId2.getId());
                                messageConfirm.setConteName(byId.getContestName());
                                messageConfirm.setCreateUserId(byId2.getCreateUserId());
                                messageConfirm.setIsConfirm(0);
                                messageConfirmService.saveOrUpdate(messageConfirm);
                            }
                        }
                    }
                }
            }
        }else {
            if (!Objects.isNull(studentRegistration.get(0).getExamine())&& studentRegistration.get(0).getExamine()==1){
                if (!Objects.isNull(byId.getIsFee())&&byId.getIsFee()==0){
                    for (StudentRegistration registration : studentRegistration) {
                        StudentRegistration byId1 = studentRegistrationService.getById(registration.getId());
                        ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        resultServiceOne.setIsFinish(1);
                        contestResultService.updateById(resultServiceOne);
                        AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", points.get(1).getId())
                                .eq("registration_group_id", byId1.getRegistrationGroupId())
                                .eq("registration_group_type_id", byId1.getRegistrationGroupTypeId()));
                        if (!Objects.isNull(one))
                            insertAttendance(byId1,points.get(1).getId(),byId1.getRegistrationGroupId(),byId1.getRegistrationGroupTypeId());
                        contestResultService.updateById(resultServiceOne);
                        ContestResult contestResult = new ContestResult();
                        contestResult.setContestExtendId(points.get(1).getId());
                        contestResult.setState(0);
                        contestResult.setContestId(byId1.getContestId());
                        contestResult.setContestFormId(registration.getId());
                        contestResultService.saveOrUpdate(contestResult);
                        Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                        if (!Objects.isNull(message)) {
                            MessageConfirm messageConfirm = new MessageConfirm();
                            messageConfirm.setContestId(byId1.getContestId());
                            messageConfirm.setContestExtendId(points.get(0).getId());
                            messageConfirm.setContestFormId(byId2.getId());
                            messageConfirm.setConteName(byId.getContestName());
                            messageConfirm.setCreateUserId(byId2.getCreateUserId());
                            messageConfirm.setIsConfirm(0);
                            messageConfirmService.saveOrUpdate(messageConfirm);
                        }

                    }
                }else if(!Objects.isNull(byId.getIsFee())&&byId.getIsFee()==1){
                    for (StudentRegistration registration : studentRegistration) {
                        StudentRegistration byId1 = studentRegistrationService.getById(registration.getId());
                            if (byId1.getFeeExamine()==1){
                                ContestResult resultServiceOne = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                        .eq("contest_form_id", registration.getId()));
                                resultServiceOne.setIsFinish(1);
                                contestResultService.updateById(resultServiceOne);
                                AttendanceInstall one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                        .eq("contest_extend_id", points.get(1).getId())
                                        .eq("registration_group_id", byId1.getRegistrationGroupId())
                                        .eq("registration_group_type_id", byId1.getRegistrationGroupTypeId()));
                                if (!Objects.isNull(one))
                                    insertAttendance(byId1,points.get(1).getId(),byId1.getRegistrationGroupId(),byId1.getRegistrationGroupTypeId());
                                contestResultService.updateById(resultServiceOne);
                                ContestResult contestResult = new ContestResult();
                                contestResult.setContestExtendId(points.get(1).getId());
                                contestResult.setState(0);
                                contestResult.setContestId(byId1.getContestId());
                                contestResult.setContestFormId(registration.getId());
                                contestResultService.saveOrUpdate(contestResult);
                                Message message = messageService.getOne(new QueryWrapper<Message>().eq("contest_extend_id", points.get(0).getId()));
                                if (!Objects.isNull(message)) {
                                    MessageConfirm messageConfirm = new MessageConfirm();
                                    messageConfirm.setContestId(byId1.getContestId());
                                    messageConfirm.setContestExtendId(points.get(0).getId());
                                    messageConfirm.setContestFormId(byId2.getId());
                                    messageConfirm.setConteName(byId.getContestName());
                                    messageConfirm.setCreateUserId(byId2.getCreateUserId());
                                    messageConfirm.setIsConfirm(0);
                                    messageConfirmService.saveOrUpdate(messageConfirm);
                                }
                            }
                    }
                }
            }
        }
        boolean b = studentRegistrationService.updateBatchById(studentRegistration);
        return ApiResult.success(b);
    }

    /**
     * 详情
     * @param studentRegistration
     * @return
     */
    @PostMapping("detail")
    public ApiResult detail(@RequestBody StudentRegistration studentRegistration){
        StudentRegistration registration = registrationCompetitionPointService.detail(studentRegistration);
        return ApiResult.success(registration);
    }

    /**
     * 赛点启用-新
     * @param point
     * @return
     */
    @PostMapping("enable")
    public ApiResult enable(@RequestBody RegistrationCompetitionPoint point){
        RegistrationCompetitionPoint one = registrationCompetitionPointService.getById(point.getId());
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", one.getContestId()).orderByAsc("create_time"));
        points.stream().forEach(point1 -> {
            if (point1.getId().equals(point.getId()))
                point1.setEnable(1);
            else
                point1.setEnable(0);
            registrationCompetitionPointService.updateById(point1);
        });
        return ApiResult.success();
    }

    /**
     * 赛点启用
     * @param point
     * @return
     */
    @PostMapping("enables")
    public ApiResult enables(@RequestBody RegistrationCompetitionPoint point){
        RegistrationCompetitionPoint one = registrationCompetitionPointService.getById(point.getId());
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointService.list(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", one.getContestId()).orderByAsc("create_time"));
       points.stream().forEach(point1 -> {
           if (point1.getId().equals(point.getId()))
               point1.setEnable(1);
           else
               point1.setEnable(0);
           registrationCompetitionPointService.updateById(point1);
       });
            for (int i=1;i<points.size();i++){
                if (points.get(i).getId().equals(point.getId())){
                    List<ContestResult> results;
                    if (points.get(1).getId().equals(point.getId()))
                        results = contestResultService.list(new QueryWrapper<ContestResult>()
                                .eq("contest_extend_id", points.get(i - 1).getId())
                                .eq("is_finish", 1));
                    else
                        results = contestResultService.list(new QueryWrapper<ContestResult>()
                                .eq("contest_extend_id", points.get(i - 1).getId())
                                .eq("state", 1));

                    results.stream().forEach(contestResult -> {
                        contestResult.setId(null);
                        contestResult.setContestExtendId(point.getId());
                        StudentRegistration byId = studentRegistrationService.getById(contestResult.getContestFormId());
                        AttendanceInstall install;
                        if (Objects.isNull(byId.getRegistrationGroupTypeId())){
                            install = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                .eq("contest_extend_id", point.getId())
                                .eq("registration_group_id",byId.getRegistrationGroupId()));
                        }else {
                            install = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                                    .eq("contest_extend_id", point.getId())
                                    .eq("registration_group_id",byId.getRegistrationGroupId())
                                    .eq("registration_group_type_id",byId.getRegistrationGroupTypeId()));
                        }
                        if (!Objects.isNull(install)){
                            insertAttendance(byId,point.getId(),byId.getRegistrationGroupId(),byId.getRegistrationGroupTypeId());
                        } else
                            contestResult.setState(0);
                        contestResultService.save(contestResult);
                    });
                }
            }
       // }
        return ApiResult.success();
    }

    /**
     * 报名学员详情表
     * @param studentRegistration
     * @return
     */
    @PostMapping("application")
    public ApiResult application(@RequestBody StudentRegistration studentRegistration){
        StudentRegistration registration =  registrationCompetitionPointService.application(studentRegistration.getId());
        return ApiResult.success(registration);
    }




    @PostMapping("examines")
    public ApiResult examine(@RequestBody List<StudentRegistration> studentRegistration){
        StudentRegistration byId = studentRegistrationService.getById(studentRegistration.get(0));
        User user = UserThreadLocal.get();
        for (StudentRegistration registration : studentRegistration) {
            if(!Objects.isNull(registration.getExamine())){
                    registration.setExamineDate(new Date());
                    registration.setExamineUser(user.getNickname());

            }
            if(!Objects.isNull(registration.getWorksExamine())){
                    registration.setWorksExamineDate(new Date());
                    registration.setWorksExamineUser(user.getNickname());
            }

            if (!Objects.isNull(registration.getExamine())){
                if (registration.getExamine()==2){
                    StudentRegistration one = studentRegistrationService.getById(registration);
                    if (one.getIsFee()==1)
                        registration.setFeeExamine(2);
                }

            }else if (!Objects.isNull(registration.getWorksExamine())){
                StudentRegistration one = studentRegistrationService.getById(registration);
                if (registration.getWorksExamine()==1){
                    if (one.getIsFee()==1&&one.getFeeExamine()==1){
                        ContestResult one1 = contestResultService.getOne(new QueryWrapper<ContestResult>()
                                .eq("contest_form_id", registration.getId()));
                        one1.setIsFinish(1);
                        contestResultService.updateById(one1);
                    }
                }
            }
            studentRegistrationService.updateById(registration);
        }

        return ApiResult.success();
    }

    /**
     * 杯赛详情/报名参数
     * @param contest
     * @return
     */
    @PostMapping("cupDetail")
    public ApiResult cupDetails(@RequestBody Contest contest){
        ContestModel contestModel =  registrationCompetitionPointService.cupDetails(contest.getId());
        return ApiResult.success(contestModel);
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
}

