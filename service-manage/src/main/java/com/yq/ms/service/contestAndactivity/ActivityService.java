package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.ActivityData;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 活动 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface ActivityService extends IService<Activity> {


    IPage<StudentRegistration> entryMessage(EventDynamicsModel vo);

    StudentRegistration entryMessageDetail(EventDynamicsModel vo);

    List<ActivityData> activityEvery(Date activityDate);

    List<ActivityData> activityEveryDetail(Long id, List<String> time);

    IPage<StudentRegistration> activityEveryUser(EventDynamicsModel eventDynamicsModel);
}
