package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityGwc;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.commodity.CommodityGwcMapper;
import com.yq.ms.mapper.commodity.CommodityTypeMapper;
import com.yq.ms.service.commodity.CommodityGwcService;
import com.yq.ms.service.commodity.CommodityTypeService;
import com.yq.ms.vo.CommodityInformationVo;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 商品-购物车 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommodityGwcServiceImpl extends ServiceImpl<CommodityGwcMapper, CommodityGwc> implements CommodityGwcService {

    @Resource
    CommodityGwcMapper commodityGwcMapper;

    @Override
    public void add(CommodityGwc commodityGwc) {
        Long userId = UserThreadLocal.get().getId();
        commodityGwcMapper.deleteById(userId,commodityGwc.getCommodityId());
        commodityGwc.setUserId(userId);
        commodityGwcMapper.insert(commodityGwc);
    }

    @Override
    public void delete(CommodityGwc commodityGwc) {
        Long userId = UserThreadLocal.get().getId();
        List<Long> commodityIds = commodityGwc.getCommodityIds();
        for (int i = 0; i < commodityIds.size(); i++) {
            commodityGwcMapper.deleteById(userId,commodityIds.get(i));
        }

    }

    @Override
    public IPage<CommodityInformation> page(CommodityInformationVo pageVo) {
        pageVo.setUserId(UserThreadLocal.get().getId());
        IPage<CommodityInformation> iPage=new Page<>(pageVo.getPage(), pageVo.getSize());
        commodityGwcMapper.page(iPage,pageVo);
        return iPage;
    }

    @Override
    public Integer sfjrgwc(CommodityGwc commodityGwc) {
        Long userId = UserThreadLocal.get().getId();
        QueryWrapper<CommodityGwc> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("commodity_id",commodityGwc.getCommodityId());
        queryWrapper.eq("user_id",userId);
        boolean equals = commodityGwcMapper.equals("queryWrapper");
        if (equals){
            return 1;
        }
        return 0;
    }
}
