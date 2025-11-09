package com.yq.ms.mapper.basics;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.basics.BasicsBanner;
import com.yq.ms.vo.BasicsBannerVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 基础信息-banner Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
public interface BasicsBannerMapper extends BaseMapper<BasicsBanner> {

    IPage<BasicsBanner> page(IPage<BasicsBanner> iPage,@Param("v") BasicsBannerVo vo);
}
