package com.yq.ms.service.area;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.common.PageVo;

import java.util.List;

/**
 * <p>
 * 区域表 服务类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
public interface AreaAreaService extends IService<AreaArea> {

    IPage<AreaArea> page(PageVo vo);
}
