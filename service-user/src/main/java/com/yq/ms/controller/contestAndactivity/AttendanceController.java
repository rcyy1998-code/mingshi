package com.yq.ms.controller.contestAndactivity;


import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.service.contestAndactivity.*;
import com.yq.ms.utils.RedisUtil;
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
 * 签到表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    @Resource
    AttendanceService attendanceService;
    @Resource
    StudentRegistrationService studentRegistrationService;
    @Resource
    AttendanceInstallService attendanceInstallService;
    @Resource
    JudgesService judgesService;
    @Resource
    ExaminationRoomService examinationRoomService;
    @Resource
    JudgesUserService judgesUserService;
    @Resource
    FractionService fractionService;
    @Resource
    RedisUtil redisUtil;
    /**
     *  签到
     * @param vo
     * @return
     */
    @PostMapping("addAttendance")
    public ApiResult addAttendance(@RequestBody EventDynamicsModel vo){
        Attendance attendance = attendanceService.getOne(new QueryWrapper<Attendance>()
                .eq("Content_form_id",vo.getContestFormId()));
        StudentRegistration byId = studentRegistrationService.getById(attendance.getContentFormId());
        attendance.setIsAttendance(1);
        attendance.setAttendanceType(0);
        attendance.setAttendanceTime(new Date());
        List<Attendance> list = attendanceService.list(new QueryWrapper<Attendance>()
                .eq("contest_id", attendance.getContestId())
                .eq("contest_extend_id", attendance.getContestExtendId())
                .orderByDesc("attendance_number"));
        AttendanceInstall install = attendanceInstallService.getOne(new QueryWrapper<AttendanceInstall>()
                .eq("contest_extend_id", attendance.getContestExtendId()));
        String attNum;
        if (Objects.isNull(list.get(0).getAttendanceNumber()))
            attNum = generateNextNumber(1,install.getCodeNum());
        else {
//            char c =list.get(0).getAttendanceNumber().charAt(list.get(0).getAttendanceNumber().length() - 1);
//            int d = c;
            String trim = list.get(0).getAttendanceNumber().replace(install.getCode(), "").trim();
            int d = Integer.parseInt(trim);
            attNum = generateNextNumber(d, install.getCodeNum());
        }
        attendance.setAttendanceNumber(install.getCode()+attNum);
        Fraction fraction = new Fraction();
        fraction.setContestExtendId(attendance.getContestExtendId());
        fraction.setContestFormId(attendance.getContentFormId());
        //分配考场
        Judges judges = judgesService.getOne(new QueryWrapper<Judges>()
                .eq("contest_extend_id", attendance.getContestExtendId())
                .eq("registration_group_id",byId.getRegistrationGroupId())
                .eq("registration_group_type_id",byId.getRegistrationGroupTypeId()));
        List<ExaminationRoom> rooms = examinationRoomService.list(new QueryWrapper<ExaminationRoom>()
                .eq("contest_extend_id", attendance.getContestExtendId())
                .eq("judges_set_id",judges.getId())
        );
        JudgesUser judgesUser = new JudgesUser();
        judgesUser.setContestFormId(attendance.getContentFormId());
        judgesUser.setContestExtendId(attendance.getContestExtendId());
        if (!redisUtil.hasKey(attendance.getContestExtendId().toString())){
            redisUtil.set(attendance.getContestExtendId().toString(),1);
            judgesUser.setRoomId(rooms.get(0).getId());
            attendance.setRoomId(rooms.get(0).getId());
            String str =  "["+rooms.get(0).getJudgeId()+"]";
            List<Long> ids =  (List<Long>)JSONArray.parse(str);
            for (int i =0;i<judges.getScoringMethodTime();i++){
                for (Long id : ids) {
                    fraction.setTimes(i+1);
                    fraction.setUserId(id);
                    fractionService.saveOrUpdate(fraction);
                    fraction.setId(null);
                }
            }
        }else {
            Integer inte =(Integer) redisUtil.get(attendance.getContestExtendId().toString());
            redisUtil.set(attendance.getContestExtendId().toString(),inte+1);
            if (rooms.size()>inte){
                judgesUser.setRoomId(rooms.get(inte).getId());
                attendance.setRoomId(rooms.get(inte).getId());
                String str =  "["+rooms.get(inte).getJudgeId()+"]";
                List<Long> ids =  (List<Long>)JSONArray.parse(str);

                for (int i =0;i<judges.getScoringMethodTime();i++){
                    for (Long id : ids) {
                        fraction.setTimes(i+1);
                        fraction.setUserId(id);
                        fractionService.saveOrUpdate(fraction);
                        fraction.setId(null);
                    }
                }

            }else {
                int i = inte % rooms.size();
                judgesUser.setRoomId(rooms.get(i).getId());
                attendance.setRoomId(rooms.get(i).getId());
                String str =  "["+rooms.get(i).getJudgeId()+"]";
                List<Long> ids =  (List<Long>) JSONArray.parse(str);
                for (int j =0;j<judges.getScoringMethodTime();j++){
                    for (Long id : ids) {
                        fraction.setTimes(j+1);
                        fraction.setUserId(id);
                        fractionService.saveOrUpdate(fraction);
                        fraction.setId(null);
                    }
                }
            }
        }
        boolean save = attendanceService.updateById(attendance);
        judgesUserService.save(judgesUser);
        return ApiResult.success(save);
    }

    public String generateNextNumber(Integer currentNumber,Integer length) {
        currentNumber++;
        String formattedNumber = String.format("%0" + length + "d", currentNumber);
        return formattedNumber;
    }

    /**
     * 活动签到
     * @param vo
     * @return
     */
    @PostMapping("activityAttendance")
    public ApiResult activityAttendance(@RequestBody EventDynamicsModel vo){
        Attendance attendance = attendanceService.getOne(new QueryWrapper<Attendance>()
                .eq("Content_form_id",vo.getContestFormId()));
        attendance.setIsAttendance(1);
        attendance.setAttendanceType(0);
        attendance.setAttendanceTime(new Date());
        boolean b = attendanceService.saveOrUpdate(attendance);
        return ApiResult.success(b);
    }

}

