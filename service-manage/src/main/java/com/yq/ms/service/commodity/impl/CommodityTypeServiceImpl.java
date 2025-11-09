package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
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
    public void add(CommodityType commodityType) {
        QueryWrapper<CommodityType> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",commodityType.getType());
        queryWrapper.eq("organization_id",commodityType.getOrganizationId());
        queryWrapper.eq("dl_id",commodityType.getDlId());
        queryWrapper.eq("zy_id",commodityType.getZyId());
        queryWrapper.eq("name",commodityType.getName());
        boolean exists = commodityTypeMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }

        commodityType.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        commodityTypeMapper.insert(commodityType);
    }

    @Override
    public void delete(CommodityType commodityType) {
        commodityTypeMapper.deleteById(commodityType.getId());
    }

    @Override
    public void update(CommodityType commodityType) {
        QueryWrapper<CommodityType> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",commodityType.getType());
        queryWrapper.eq("organization_id",commodityType.getOrganizationId());
        queryWrapper.eq("dl_id",commodityType.getDlId());
        queryWrapper.eq("zy_id",commodityType.getZyId());
        queryWrapper.eq("name",commodityType.getName());
        queryWrapper.notIn("id",commodityType.getId());
        boolean exists = commodityTypeMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        CommodityType type = commodityTypeMapper.selectById(commodityType.getId());
        if (type!=null){
            type.setName(commodityType.getName());
            type.setType(commodityType.getType());
            type.setDlId(commodityType.getDlId());
            type.setZyId(commodityType.getZyId());
            commodityTypeMapper.updateById(type);
        }
    }

    @Override
    public IPage<CommodityType> page(CommodityTypeVo pageVo) {
        IPage<CommodityType> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        commodityTypeMapper.page(iPage,pageVo);
        return iPage;
    }
}
