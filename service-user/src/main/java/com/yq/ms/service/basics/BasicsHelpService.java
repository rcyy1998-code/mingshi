package com.yq.ms.service.basics;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.BasicsHelp;
import com.yq.ms.entity.common.PageVo;

/**
 * <p>
 * 基础信息-帮助 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface BasicsHelpService extends IService<BasicsHelp> {

    IPage<BasicsHelp> page(PageVo pageVo);
}
