package com.yq.ms.service.contestAndactivity.impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.Attendance;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.contestAndactivity.ActivityMapper;
import com.yq.ms.mapper.contestAndactivity.AttendanceMapper;
import com.yq.ms.mapper.contestAndactivity.ContestMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 活动 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {
    @Resource
    ActivityMapper activityMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    AttendanceMapper attendanceMapper;
    @Override
    public IPage<StudentRegistration> entryMessage(EventDynamicsModel vo) {
        IPage<StudentRegistration> page = new Page<>(vo.getPage(),vo.getSize());
        page = activityMapper.entryMessage(page,vo);
        return page;
    }



    @Override
    public List<ActivityData> activityEvery(Date activityDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        String format = dateFormat.format(activityDate);
        List<Activity> activities = activityMapper.selectList(new QueryWrapper<>());
        if (activities.size()>0){
            ArrayList<ActivityData> activityData = new ArrayList<>();
            for (Activity activity : activities) {
                Integer integer = activityMapper.activityEvery(format, activity.getId());
                ActivityData data = new ActivityData();
                data.setName(activity.getActivityName());
                data.setSum(integer);
                activityData.add(data);
            }
            return activityData;
        }
        return null;
    }

    @Override
    public List<ActivityData> activityEveryDetail(Long id, List<String> time) {
        ArrayList<ActivityData> activityData = new ArrayList<>();
        for (String s : time) {
            ActivityData data = new ActivityData();
            Integer integer = activityMapper.activityEvery(s,id);
            data.setTime(s);
            data.setSum(integer);
            activityData.add(data);
        }
        return activityData;
    }

    @Override
    public IPage<StudentRegistration> activityEveryUser(EventDynamicsModel eventDynamicsModel) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM");
        String format = dateFormat.format(eventDynamicsModel.getActivityDate());
        IPage<StudentRegistration> page = new Page<>(eventDynamicsModel.getPage(),eventDynamicsModel.getSize());
        page = activityMapper.activityEveryUser(page,eventDynamicsModel.getId(),format);
        return page;
    }


    @Override
    public IPage<Activity> myActivity(EventDynamicsModel model) {
        User user = UserThreadLocal.get();
        model.setCreateUserId(user.getId());
        IPage<Activity> page =  new Page<>(model.getPage(),model.getSize());
        String format = DateTimeUtil.format(new Date(), "yyyy-MM-dd");
        model.setNowDate(format);
        page =  activityMapper.myActivity(page,model);
        if (!Objects.isNull(model.getType())&&page.getRecords().size()>0){
            for (Activity record : page.getRecords()) {
                Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                        .eq("content_form_id", record.getContestFormId())
                        .eq("activity_id", record.getId()));
                if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==0)
                    record.setIsAttendance(0);
                else if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==1)
                    record.setIsAttendance(1);
                if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==3){
                    record.setType(5);
                    continue;
                }else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==5){
                    record.setType(5);
                    continue;
                }
                record.setType(model.getType());
            }
        }else if (Objects.isNull(model.getType())&&page.getRecords().size()>0){
            for (Activity record : page.getRecords()) {
                Attendance attendance = attendanceMapper.selectOne(new QueryWrapper<Attendance>()
                        .eq("content_form_id", record.getContestFormId())
                        .eq("activity_id", record.getId()));
                if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==0)
                    record.setIsAttendance(0);
                else if (!Objects.isNull(attendance)&&attendance.getIsAttendance()==1)
                    record.setIsAttendance(1);
                long entryTimeBegin = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getEntryTimeBegin())
                        .replaceAll("-", ""));
                long entryTimeOver = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getEntryTimeOver())
                        .replaceAll("-", ""));
                long now = Long.parseLong(DateTimeUtil.getStrDateTime3(new Date())
                        .replaceAll("-", ""));
                long activityTimeBegin = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getActivityTimeBegin())
                        .replaceAll("-", ""));
                long activityTimeOver = Long.parseLong(DateTimeUtil.getStrDateTime3(record.getActivityTimeOver())
                        .replaceAll("-", ""));
                if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==3){
                    record.setType(5);
                    continue;
                }else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==5){
                    record.setType(5);
                    continue;
                }else if (record.getStudentExamine()==2&&!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==3){
                    record.setType(5);
                    continue;
                }
                else if (record.getStudentExamine()==2&&Objects.isNull(record.getFeeExamine())){
                    record.setType(5);
                    continue;
                }
                else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==0){
                    record.setType(1);
                    continue;
                }

                else if (entryTimeBegin<=now&& entryTimeOver>=now&&record.getStudentExamine()==0&&Objects.isNull(record.getFeeExamine())){
                    record.setType(2);
                    continue;
                }else if (entryTimeBegin<=now&& entryTimeOver>=now&&record.getStudentExamine()==0
                        &&!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==1){
                    record.setType(2);
                    continue;
                }
                else if (entryTimeBegin<=now&& entryTimeOver>=now&&record.getStudentExamine()==0
                        &&!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==0){
                    record.setType(2);
                    continue;
                }else if (!Objects.isNull(record.getFeeExamine())&&record.getFeeExamine()==2){
                    record.setType(4);
                    continue;
                }
                else if (entryTimeBegin<=now&& entryTimeOver>=now&&record.getStudentExamine()==1){
                    record.setType(3);
                    continue;

                } else if (activityTimeBegin<=now&& activityTimeOver>=now){
                    record.setType(3);
                    continue;
                }else if (activityTimeOver>now){
                    record.setType(5);
                    continue;
                }
            }
        }

        return page;
    }
}
