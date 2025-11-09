package com.yq.ms.mapper.commodity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.vo.CommodityTypeVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 商品-商品类型 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityTypeMapper extends BaseMapper<CommodityType> {


    IPage<CommodityType> page(IPage<CommodityType> iPage,@Param("v") CommodityTypeVo pageVo);
}
