package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.CommodityInformationDto;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.vo.CommodityInformationVo;

import java.util.List;

/**
 * <p>
 * 商品-商品信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityInformationService extends IService<CommodityInformation> {

    void add(CommodityInformation commodityInformation);
    void update(CommodityInformation commodityInformation);
    void delete(CommodityInformation commodityInformation);
    void audit(CommodityInformation commodityInformation);
    IPage<CommodityInformation> page(CommodityInformationVo vo);

    List<CommodityInformationDto> dlzb1();
    List<CommodityInformationDto> dlzb2();
    List<CommodityInformationDto> dlzb3(CommodityInformationVo vo);
    List<CommodityInformationDto> dlzb4(CommodityInformationVo vo);
}
