package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.commodity.CommodityDirectory;
import com.yq.ms.mapper.commodity.CommodityDirectoryMapper;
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
    public IPage<CommodityDirectory> page(CommoditySpecificationsVo pageVo) {
        IPage<CommodityDirectory> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<CommodityDirectory> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",pageVo.getCommodityId());
        commodityDirectoryMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
