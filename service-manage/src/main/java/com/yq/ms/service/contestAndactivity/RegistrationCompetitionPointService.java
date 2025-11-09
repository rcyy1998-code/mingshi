package com.yq.ms.service.contestAndactivity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.ContestModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 报名赛点 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface RegistrationCompetitionPointService extends IService<RegistrationCompetitionPoint> {


    IPage<StudentRegistration> pageExamine(EventDynamicsModel vo);

    IPage<StudentRegistration> pageExamineRefuse(EventDynamicsModel vo);

    StudentRegistration detail(StudentRegistration studentRegistration);

    StudentRegistration application(Long id);

    ContestModel cupDetails(Long id);
}
