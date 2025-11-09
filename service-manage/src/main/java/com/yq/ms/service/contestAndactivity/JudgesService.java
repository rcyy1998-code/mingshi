package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 评委打分创建表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface JudgesService extends IService<Judges> {


    IPage<Judges> pageCup(EventDynamicsModel model);

    Page<Judges> selpage(EventDynamicsModel judges);
}
