package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.commodity.CommodityDirectory;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.commodity.CommodityDirectoryMapper;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.service.commodity.CommodityDirectoryService;
import com.yq.ms.vo.CommoditySpecificationsVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-视频目录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommodityDirectoryServiceImpl extends ServiceImpl<CommodityDirectoryMapper, CommodityDirectory> implements CommodityDirectoryService {

    @Resource
    CommodityDirectoryMapper commodityDirectoryMapper;
    @Override
    public void add(CommodityDirectory commodityDirectory) {
        QueryWrapper<CommodityDirectory> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",commodityDirectory.getCommodityId());
        queryWrapper.eq("name",commodityDirectory.getName());
        boolean exists = commodityDirectoryMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        commodityDirectoryMapper.insert(commodityDirectory);
    }

    @Override
    public void delete(CommodityDirectory commoditySpecifications) {
        commodityDirectoryMapper.deleteById(commoditySpecifications.getId());
    }

    @Override
    public void update(CommodityDirectory commodityDirectory) {
        QueryWrapper<CommodityDirectory> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",commodityDirectory.getCommodityId());
        queryWrapper.eq("name",commodityDirectory.getName());
        queryWrapper.notIn("id",commodityDirectory.getId());
        boolean exists = commodityDirectoryMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        CommodityDirectory commoditySpecifications1 = commodityDirectoryMapper.selectById(commodityDirectory.getId());
        if (commoditySpecifications1!=null){
            commoditySpecifications1.setName(commodityDirectory.getName());
            commoditySpecifications1.setUrl(commodityDirectory.getUrl());
            commodityDirectoryMapper.updateById(commoditySpecifications1);
        }
    }

    @Override
    public IPage<CommodityDirectory> page(CommoditySpecificationsVo pageVo) {
        IPage<CommodityDirectory> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<CommodityDirectory> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",pageVo.getCommodityId());
        commodityDirectoryMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
