package com.yq.ms.mapper.commodity;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.CommodityInformationDto;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.vo.CommodityInformationVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 商品-商品信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
public interface CommodityInformationMapper extends BaseMapper<CommodityInformation> {

    @Delete("DELETE FROM t_commodity_information WHERE id=#{id}")
    Long sc(Long id);

    IPage<CommodityInformation> page(IPage<CommodityInformation> iPage, @Param("v") CommodityInformationVo vo);
    IPage<CommodityInformation> pageYh(IPage<CommodityInformation> iPage, @Param("v") CommodityInformationVo vo);


    List<CommodityInformationDto> dlzb1(@Param("organizationId")Long organizationId);
    List<CommodityInformationDto> dlzb2(@Param("organizationId")Long organizationId);
    List<CommodityInformationDto> dlzb3(@Param("organizationId")Long organizationId,@Param("dlId")Long dlId,@Param("bxId")Long bxId);
    List<CommodityInformationDto> dlzb4(@Param("organizationId")Long organizationId,@Param("teacherId")Long teacherId);
}
