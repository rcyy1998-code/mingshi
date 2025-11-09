package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.Merit;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 奖状创建表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface MeritService extends IService<Merit> {

    IPage<Merit> pageToMerit(EventDynamicsModel model);

    Merit detail(Long id);
}
