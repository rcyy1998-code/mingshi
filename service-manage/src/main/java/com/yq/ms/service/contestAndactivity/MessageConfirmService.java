package com.yq.ms.service.contestAndactivity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.MessageConfirm;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

/**
 * <p>
 * 用户确认表 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface MessageConfirmService extends IService<MessageConfirm> {

    IPage<MessageConfirm> pages(EventDynamicsModel model);
}
