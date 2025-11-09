package com.yq.ms.mapper.contestAndactivity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import org.springframework.data.repository.query.Param;

/**
 * <p>
 * 活动 Mapper 接口
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface ActivityMapper extends BaseMapper<Activity> {

    IPage<StudentRegistration> entryMessage(@Param("page")IPage<StudentRegistration> page,@Param("page")EventDynamicsModel vo);

    IPage<Activity> myActivity(@Param("page")IPage<Activity> page,@Param("model") EventDynamicsModel model);

    StudentRegistration entryMessageDetail(@Param("formId")Long formId);

    Integer activityEvery(@Param("date")String date,@Param("activityId")Long activityId);

    IPage<StudentRegistration> activityEveryUser(@Param("page")IPage<StudentRegistration> page,@Param("activityId") Long activityId,
                                                 @Param("date")String date);
}
