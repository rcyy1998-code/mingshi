package com.yq.ms.service.contestAndactivity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

import java.util.List;

/**
 * <p>
 * 报名赛点 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface RegistrationCompetitionPointService extends IService<RegistrationCompetitionPoint> {
    List<RegistrationCompetitionPoint> pointMessage(EventDynamicsModel model);

    RegistrationCompetitionPoint nowpointMessage(EventDynamicsModel model);
}
