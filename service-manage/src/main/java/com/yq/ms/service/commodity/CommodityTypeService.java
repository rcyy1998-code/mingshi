package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.CommodityTypeVo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 商品-商品类型 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityTypeService extends IService<CommodityType> {

    void add(CommodityType commodityType);
    void delete(CommodityType commodityType);
    void update(CommodityType commodityType);
    IPage<CommodityType> page(CommodityTypeVo pageVo);


}
