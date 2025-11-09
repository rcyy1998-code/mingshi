package com.yq.ms.service.commodity;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.commodity.CommodityDirectory;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.CommoditySpecificationsVo;

/**
 * <p>
 * 商品-视频目录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityDirectoryService extends IService<CommodityDirectory> {

    void add(CommodityDirectory commodityDirectory);
    void delete(CommodityDirectory commodityDirectory);
    void update(CommodityDirectory commodityDirectory);
    IPage<CommodityDirectory> page(CommoditySpecificationsVo pageVo);
}
