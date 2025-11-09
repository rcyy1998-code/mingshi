package com.yq.ms.mapper.commodity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.commodity.CommodityGwc;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.CommodityInformationVo;
import com.yq.ms.vo.CommodityTypeVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 商品-购物车 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityGwcMapper extends BaseMapper<CommodityGwc> {


    @Delete("DELETE FROM t_commodity_gwc WHERE user_id=#{userId} and commodity_id=#{commodityId}")
    Long deleteById(@Param("userId") Long id,@Param("commodityId") Long commodityId);


    IPage<CommodityInformation> page(IPage<CommodityInformation> iPage,@Param("v") CommodityInformationVo pageVo);
}
