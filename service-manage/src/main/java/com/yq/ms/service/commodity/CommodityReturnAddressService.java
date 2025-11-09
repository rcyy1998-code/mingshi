package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityReturnAddress;

/**
 * <p>
 * 商品-退回地址 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityReturnAddressService extends IService<CommodityReturnAddress> {

    CommodityReturnAddress get(Long organizationId);
    void update(CommodityReturnAddress commodityReturnAddress);
}
