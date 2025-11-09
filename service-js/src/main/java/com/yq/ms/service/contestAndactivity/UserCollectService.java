package com.yq.ms.service.contestAndactivity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.contestAndactivity.UserCollect;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;

import java.util.Map;

/**
 * <p>
 * 活动 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface UserCollectService extends IService<UserCollect> {

    Map activityUserCollect(EventDynamicsModel eventDynamicsModel);

    Integer cxsfsc(UserCollect userCollect);
    Long cxssl(UserCollect userCollect);
}
