package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.service.commodity.CommoditySpecificationsService;
import com.yq.ms.vo.CommoditySpecificationsVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-商品规格 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommoditySpecificationsServiceImpl extends ServiceImpl<CommoditySpecificationsMapper, CommoditySpecifications> implements CommoditySpecificationsService {

    @Resource
    CommoditySpecificationsMapper commoditySpecificationsMapper;

    @Override
    public IPage<CommoditySpecifications> page(CommoditySpecificationsVo pageVo) {
        IPage<CommoditySpecifications> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<CommoditySpecifications> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",pageVo.getCommodityId());
        queryWrapper.orderByAsc("xh");
        commoditySpecificationsMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
