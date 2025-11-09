package com.yq.ms.service.contestAndactivity;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.SysDic;

/**
 * <p>
 * 字典库 服务类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
public interface SysDicService extends IService<SysDic> {

    IPage<SysDic> selectPage(PageVo pageVo);
}
