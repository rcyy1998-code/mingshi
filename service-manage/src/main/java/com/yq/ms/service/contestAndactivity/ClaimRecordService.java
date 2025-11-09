package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.ClaimRecord;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 领取记录 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface ClaimRecordService extends IService<ClaimRecord> {

    IPage<ClaimRecord> pages(EventDynamicsModel eventDynamicsModel);

    void excel(EventDynamicsModel eventDynamicsModel);
}
