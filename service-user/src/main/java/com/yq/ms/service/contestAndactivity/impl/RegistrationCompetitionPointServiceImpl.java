package com.yq.ms.service.contestAndactivity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.ContestResult;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.AttendanceMapper;
import com.yq.ms.mapper.contestAndactivity.ContestResultMapper;
import com.yq.ms.mapper.contestAndactivity.RegistrationCompetitionPointMapper;
import com.yq.ms.mapper.contestAndactivity.StudentRegistrationMapper;
import com.yq.ms.service.contestAndactivity.RegistrationCompetitionPointService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 报名赛点 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class RegistrationCompetitionPointServiceImpl extends ServiceImpl<RegistrationCompetitionPointMapper, RegistrationCompetitionPoint> implements RegistrationCompetitionPointService {
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    StudentRegistrationMapper studentRegistrationMapper;
    @Resource
    AttendanceMapper attendanceMapper;
    @Resource
    ContestResultMapper contestResultMapper;
    @Override
    public List<RegistrationCompetitionPoint> pointMessage(EventDynamicsModel model) {
        List<RegistrationCompetitionPoint> points =  registrationCompetitionPointMapper.pointMessage(model.getContestFormId(),model.getContestId());
        StudentRegistration studentRegistration = studentRegistrationMapper.selectById(model.getContestFormId());
        if (studentRegistration.getExamine()==1){
            if (studentRegistration.getIsFee()==0||(studentRegistration.getIsFee()==1&&studentRegistration.getFeeExamine()==1)){
                if (!Objects.isNull(studentRegistration.getIsWorks())&&studentRegistration.getIsWorks()==1&&studentRegistration.getWorksExamine()==1){
                    points.get(0).setIspass(1);
                }else if (Objects.isNull(studentRegistration.getIsWorks()))
                    points.get(0).setIspass(1);
            }

        }else
            points.get(0).setIspass(0);

        for (int i = 0; i< points.size()-1;i++) {
            if (i>0&&!Objects.isNull(points.get(i).getEnable())&&points.get(i).getEnable()==1){
                Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                        .eq("content_form_id", model.getContestFormId())
                        .eq("contest_extend_id", points.get(i).getId()));
                if (Objects.isNull(attendance))
                    points.get(i).setIsAttendance(-1);
                else if (attendance.getIsAttendance()==0)
                    points.get(i).setIsAttendance(0);
                else
                    points.get(i).setIsAttendance(1);

            }

        }

        return points;
    }

    @Override
    public RegistrationCompetitionPoint nowpointMessage(EventDynamicsModel model) {

        RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectOne(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", model.getContestId())
                .eq("enable",1));
        List<RegistrationCompetitionPoint> points = registrationCompetitionPointMapper.selectList(new QueryWrapper<RegistrationCompetitionPoint>()
                .eq("contest_id", point.getContestId())
                .lt("create_time", point.getCreateTime())
                .orderByDesc("create_time"));

        ContestResult contestResult = contestResultMapper.selectOne(new QueryWrapper<ContestResult>()
                .eq("contest_form_id", model.getContestFormId())
                .eq("contest_extend_id", point.getId()));
        if (!Objects.isNull(contestResult)){
            point.setState(contestResult.getState());
            for (int i = 0; i<points.size();i++){
                if (points.get(i).getId().equals(point.getId())){
                    point.setTimes(i+1);
                    break;
                }
            }
            return point;
        }
        else {
            for (RegistrationCompetitionPoint registrationCompetitionPoint : points) {
                ContestResult contestResult1 = contestResultMapper.selectOne(new QueryWrapper<ContestResult>()
                        .eq("contest_form_id", model.getContestFormId())
                        .eq("contest_extend_id", registrationCompetitionPoint.getId()));
                if (!Objects.isNull(contestResult1)){
                    registrationCompetitionPoint.setState(contestResult1.getState());
                    for (int i = 0; i<points.size();i++){
                        if (points.get(i).getId().equals(registrationCompetitionPoint.getId())){
                            point.setTimes(i+1);
                            break;
                        }
                    }
                    return registrationCompetitionPoint;
                }

            }
        }
        return null;
    }
}
