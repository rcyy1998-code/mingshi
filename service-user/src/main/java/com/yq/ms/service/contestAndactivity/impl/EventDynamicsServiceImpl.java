package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.EventDynamics;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.contestAndactivity.EventDynamicsMapper;
import com.yq.ms.service.contestAndactivity.EventDynamicsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 赛事动态 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class EventDynamicsServiceImpl extends ServiceImpl<EventDynamicsMapper, EventDynamics> implements EventDynamicsService {
    @Resource
    EventDynamicsMapper eventDynamicsMapper;

    @Override
    public IPage<EventDynamics> selPage(EventDynamicsModel pageVo) {
        IPage<EventDynamics> page =  new Page<>(pageVo.getPage(),pageVo.getSize());
        page  =  eventDynamicsMapper.selUserPage(page,pageVo.getContestName(),
                pageVo.getOrganizationId(),pageVo.getType(),pageVo.getContestId());

        return page;
    }

    @Override
    public EventDynamics detail(Long dynamicsId) {
        User user = UserThreadLocal.get();
        EventDynamics dynamics =  eventDynamicsMapper.detailApp(dynamicsId,user.getId());
        return dynamics;
    }
}
