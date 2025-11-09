package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EventDynamics;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 赛事动态 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface EventDynamicsService extends IService<EventDynamics> {

    IPage<EventDynamics> selPage(EventDynamicsModel pageVo);

    EventDynamics detail(Long id);
}
