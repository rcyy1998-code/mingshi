package com.yq.ms.service.basics;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.BasicsConfigurationMessage;

/**
 * <p>
 * 基础信息-配置信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface BasicsConfigurationMessageService extends IService<BasicsConfigurationMessage> {

    BasicsConfigurationMessage byType(Integer type);
    void update(BasicsConfigurationMessage type);
}
