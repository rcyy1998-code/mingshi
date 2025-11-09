package com.yq.ms.service.basics;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.basics.BasicsBanner;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.vo.BasicsBannerVo;
import com.yq.ms.vo.CommodityTypeVo;

/**
 * <p>
 * 基础信息-banner 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface BasicsBannerService extends IService<BasicsBanner> {

    void add(BasicsBanner basicsBanner);
    void delete(BasicsBanner basicsBanner);
    void update(BasicsBanner basicsBanner);
    IPage<BasicsBanner> page(BasicsBannerVo pageVo);
}
