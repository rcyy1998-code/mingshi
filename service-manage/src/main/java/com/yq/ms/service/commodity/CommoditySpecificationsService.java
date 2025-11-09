package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.CommoditySpecificationsVo;
import com.yq.ms.vo.CommodityTypeVo;

/**
 * <p>
 * 商品-商品规格 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommoditySpecificationsService extends IService<CommoditySpecifications> {


    void add(CommoditySpecifications commodityType);
    void delete(CommoditySpecifications commodityType);
    void update(CommoditySpecifications commodityType);
    IPage<CommoditySpecifications> page(CommoditySpecificationsVo pageVo);
}
