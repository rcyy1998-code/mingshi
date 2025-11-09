package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.mapper.commodity.CommodityTypeMapper;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-商品类型 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommodityTypeServiceImpl extends ServiceImpl<CommodityTypeMapper, CommodityType> implements CommodityTypeService {

    @Resource
    CommodityTypeMapper commodityTypeMapper;

    @Override
    public IPage<CommodityType> page(CommodityTypeVo pageVo) {
        IPage<CommodityType> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        commodityTypeMapper.page(iPage,pageVo);
        return iPage;
    }
}
