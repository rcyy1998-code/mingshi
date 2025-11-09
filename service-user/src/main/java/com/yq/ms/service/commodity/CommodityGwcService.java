package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityGwc;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.CommodityInformationVo;
import com.yq.ms.vo.CommodityTypeVo;

/**
 * <p>
 * 商品-购物车 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityGwcService extends IService<CommodityGwc> {

    void add(CommodityGwc commodityGwc);
    void delete(CommodityGwc commodityGwc);
    IPage<CommodityInformation> page(CommodityInformationVo pageVo);
    Integer sfjrgwc(CommodityGwc commodityGwc);
}
