package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;

import java.util.Map;

/**
 * <p>
 * 学生报名表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface StudentRegistrationService extends IService<StudentRegistration> {

    Map add(StudentRegistration studentRegistration) throws JsonProcessingException;

    Map entryModel(StudentRegistration studentRegistration) throws JsonProcessingException;

    void teamForecast(StudentRegistration studentRegistration) throws JsonProcessingException;

    void teamOfficialRegistration(StudentRegistration studentRegistration) throws JsonProcessingException;

    StudentRegistration contestRegistrationDetail(Long id);

    StudentRegistration activityRegistrationDetail(Long contestFormId);

    void updateOnce(StudentRegistration studentRegistration) throws JsonProcessingException;

    void updateOnceActivity(StudentRegistration studentRegistration) throws JsonProcessingException;

    Map getIt(StudentRegistration studentRegistration);

    Map activityGetIt(StudentRegistration studentRegistration);
}
