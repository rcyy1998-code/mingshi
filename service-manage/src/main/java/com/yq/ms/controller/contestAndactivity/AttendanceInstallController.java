package com.yq.ms.controller.contestAndactivity;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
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
 * 签到设置 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/attendanceInstall")
public class AttendanceInstallController {
    @Resource
    AttendanceInstallService attendanceInstallService;
    @Resource
    ContestService contestService;
    @Resource
    RegistrationCompetitionPointService registrationCompetitionPointService;
    @Resource
    RegistrationGroupService registrationGroupService;
    @Resource
    GroupCategoryService groupCategoryService;


    /**
     * 签到设置添加修改
     * @param install
     * @return
     */
    @PostMapping("addAttendance")
    public ApiResult addAttendance(@RequestBody AttendanceInstall install){

        if (Objects.isNull(install.getId())){
            AttendanceInstall one;
            if (Objects.isNull(install.getRegistrationGroupTypeId())){
                one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_id", install.getContestId())
                        .eq("contest_extend_id", install.getContestExtendId())
                        .eq("registration_group_id", install.getRegistrationGroupId()));
            }else {
                one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_id", install.getContestId())
                        .eq("contest_extend_id", install.getContestExtendId())
                        .eq("registration_group_id", install.getRegistrationGroupId())
                        .eq("registration_group_type_id", install.getRegistrationGroupTypeId()));
            }
            if (Objects.isNull(one))
                attendanceInstallService.saveOrUpdate(install);
            else
                throw new MyException("该签到表已经创建!!!,请修改后再试!!!");

        }else {
            AttendanceInstall one;
            if (Objects.isNull(install.getRegistrationGroupTypeId())&&!Objects.isNull(install.getRegistrationGroupId())){
                one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_id", install.getContestId())
                        .eq("contest_extend_id", install.getContestExtendId())
                        .eq("registration_group_id", install.getRegistrationGroupId()));
                if (!Objects.isNull(one)&&!install.getId().equals(one.getId()))
                    throw new MyException("该签到表已经创建!!!,请修改后再试!!!");
                attendanceInstallService.saveOrUpdate(install);
            }else if (Objects.isNull(install.getRegistrationGroupTypeId())&&Objects.isNull(install.getRegistrationGroupId())){
                attendanceInstallService.saveOrUpdate(install);
            }else {
                one = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                        .eq("contest_id", install.getContestId())
                        .eq("contest_extend_id", install.getContestExtendId())
                        .eq("registration_group_id", install.getRegistrationGroupId())
                        .eq("registration_group_type_id", install.getRegistrationGroupTypeId()));
                if (!Objects.isNull(one)&&!install.getId().equals(one.getId()))
                    throw new MyException("该签到表已经创建!!!,请修改后再试!!!");
                attendanceInstallService.saveOrUpdate(install);
            }

        }


        return ApiResult.success();
    }

    @PostMapping("list")
    public ApiResult list(@RequestBody EventDynamicsModel install){
//        Page<AttendanceInstall> page = new Page<>(install.getPage(),install.getSize());
//        QueryWrapper<AttendanceInstall> wrapper = new QueryWrapper<>();
//        if (!Objects.isNull(install.getContestType())){
//            wrapper.eq("contest_type",install.getContestType());
//        }
//        wrapper.eq("position_id",install.getPositionId());
        Page<AttendanceInstall> page  = attendanceInstallService.selpage(install);
//        page  =  attendanceInstallService.page(page,wrapper);
        //List<AttendanceInstall> contest_id = attendanceInstallService.list(wrapper);
        if (page.getRecords().size()>0){
            for (AttendanceInstall attendanceInstall : page.getRecords()) {
                Contest byId = contestService.getById(attendanceInstall.getContestId());
                if (install.getContestType()==1){
                    Contest byId1 = contestService.getById(byId.getParentId());
                    attendanceInstall.setOneContest(byId1.getContestName());
                    attendanceInstall.setOneContestId(byId1.getId());
                }
                attendanceInstall.setContestName(byId.getContestName());
                RegistrationCompetitionPoint byId1 = registrationCompetitionPointService.getById(attendanceInstall.getContestExtendId());
                attendanceInstall.setPointName(byId1.getPointName());
                RegistrationGroup byId2 = registrationGroupService.getById(attendanceInstall.getRegistrationGroupId());
                attendanceInstall.setRegistrationGroupName(byId2.getGroupName());
                if (!Objects.isNull(attendanceInstall.getRegistrationGroupTypeId())) {
                    GroupCategory byId3 = groupCategoryService.getById(attendanceInstall.getRegistrationGroupTypeId());
                    attendanceInstall.setRegistrationGroupTypeName(byId3.getCategoryName());
                }
            }


        }
        return ApiResult.success(page);
    }

    @PostMapping("remove")
    public ApiResult remove(@RequestBody AttendanceInstall install) {
        attendanceInstallService.removeById(install);
        return ApiResult.success();
    }
    }

