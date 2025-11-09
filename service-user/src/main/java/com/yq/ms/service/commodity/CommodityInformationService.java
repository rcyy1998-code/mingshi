package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.vo.CommodityInformationVo;

/**
 * <p>
 * 商品-商品信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityInformationService extends IService<CommodityInformation> {

    IPage<CommodityInformation> page(CommodityInformationVo vo);
}
