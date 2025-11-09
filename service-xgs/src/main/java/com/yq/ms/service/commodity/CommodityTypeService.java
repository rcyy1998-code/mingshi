package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.vo.CommodityTypeVo;

/**
 * <p>
 * 商品-商品类型 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityTypeService extends IService<CommodityType> {

    IPage<CommodityType> page(CommodityTypeVo pageVo);
}
