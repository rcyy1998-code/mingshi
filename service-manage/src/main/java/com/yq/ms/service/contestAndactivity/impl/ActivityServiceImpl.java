package com.yq.ms.service.contestAndactivity.impl;


import cn.hutool.core.util.IdcardUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.contestAndactivity.ActivityService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import static com.netflix.config.DeploymentContext.ContextKey.zone;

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
    AreaContestPalaceMapper areaContestPalaceMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Resource
    GroupCategoryMapper groupCategoryMapper;
    @Override
    public IPage<StudentRegistration> entryMessage(EventDynamicsModel vo) {
        IPage<StudentRegistration> page = new Page<>(vo.getPage(),vo.getSize());
        page = activityMapper.entryMessage(page,vo);
        return page;
    }

    @Override
    public StudentRegistration entryMessageDetail(EventDynamicsModel vo) {
        StudentRegistration studentRegistration =  activityMapper.entryMessageDetail(vo.getId());
        if (Objects.isNull(studentRegistration.getOrganName())){
            Contest contest = contestMapper.selectById(studentRegistration.getContestId());
            Organization organization = organizationMapper.selectById(contest.getCreateUserId());
            studentRegistration.setOrganName(organization.getName());
        }
        if (Objects.isNull(studentRegistration.getActivityId())){
            AreaContestPalace areaContestPalace = areaContestPalaceMapper.selectById(studentRegistration.getZoneId());
            studentRegistration.setZoneName(areaContestPalace.getEntryAreaName());
            RegistrationGroup registrationGroup = registrationGroupMapper.selectById(studentRegistration.getRegistrationGroupId());
            studentRegistration.setRegistrationGroupName(registrationGroup.getGroupName());
            if (!Objects.isNull(studentRegistration.getRegistrationGroupTypeId())){
                GroupCategory groupCategory = groupCategoryMapper.selectById(studentRegistration.getRegistrationGroupTypeId());
                studentRegistration.setGroupCateName(groupCategory.getCategoryName());
            }
        }
        int ageByIdCard = IdcardUtil.getAgeByIdCard(studentRegistration.getIdCard());
        studentRegistration.setAge(ageByIdCard);

        return studentRegistration;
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
}
