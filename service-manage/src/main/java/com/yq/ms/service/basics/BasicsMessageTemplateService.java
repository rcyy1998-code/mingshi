package com.yq.ms.service.basics;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.BasicsMessageTemplate;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.BasicsMessageTemplateVo;

/**
 * <p>
 * 消息模版 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface BasicsMessageTemplateService extends IService<BasicsMessageTemplate> {

    IPage<BasicsMessageTemplate> page(BasicsMessageTemplateVo vo);
}
