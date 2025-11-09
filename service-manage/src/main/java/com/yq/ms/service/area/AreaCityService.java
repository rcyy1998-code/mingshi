package com.yq.ms.service.area;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.area.AreaCity;
import com.yq.ms.entity.common.PageVo;

/**
 * <p>
 * 城市表 服务类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
public interface AreaCityService extends IService<AreaCity> {


    IPage<AreaCity> page(PageVo vo);
}
