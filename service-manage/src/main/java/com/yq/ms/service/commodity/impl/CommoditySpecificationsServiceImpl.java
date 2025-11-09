package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.mapper.commodity.CommodityTypeMapper;
import com.yq.ms.service.commodity.CommoditySpecificationsService;
import com.yq.ms.vo.CommoditySpecificationsVo;
import com.yq.ms.vo.CommodityTypeVo;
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
    public void add(CommoditySpecifications commoditySpecifications) {
        QueryWrapper<CommoditySpecifications> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",commoditySpecifications.getCommodityId());
        queryWrapper.eq("name",commoditySpecifications.getName());
        boolean exists = commoditySpecificationsMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        commoditySpecifications.setNumberFreeze(0);
        commoditySpecificationsMapper.insert(commoditySpecifications);
    }

    @Override
    public void delete(CommoditySpecifications commoditySpecifications) {
        commoditySpecificationsMapper.deleteById(commoditySpecifications.getId());
    }

    @Override
    public void update(CommoditySpecifications commoditySpecifications) {
        QueryWrapper<CommoditySpecifications> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",commoditySpecifications.getCommodityId());
        queryWrapper.eq("name",commoditySpecifications.getName());
        queryWrapper.notIn("id",commoditySpecifications.getId());
        boolean exists = commoditySpecificationsMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        CommoditySpecifications commoditySpecifications1 = commoditySpecificationsMapper.selectById(commoditySpecifications.getId());
        if (commoditySpecifications1!=null){
            commoditySpecifications1.setName(commoditySpecifications.getName());
            commoditySpecifications1.setOriginalPrice(commoditySpecifications.getOriginalPrice());
            commoditySpecifications1.setCurrentPrice(commoditySpecifications.getCurrentPrice());
            commoditySpecifications1.setNumber(commoditySpecifications.getNumber());
            commoditySpecifications1.setXh(commoditySpecifications.getXh());
            commoditySpecificationsMapper.updateById(commoditySpecifications1);
        }
    }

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
