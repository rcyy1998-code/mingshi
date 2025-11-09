package com.yq.ms.service.commodity.impl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.commodity.CommodityReturnAddress;
import com.yq.ms.mapper.commodity.CommodityReturnAddressMapper;
import com.yq.ms.service.commodity.CommodityReturnAddressService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 商品-退回地址 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommodityReturnAddressServiceImpl extends ServiceImpl<CommodityReturnAddressMapper, CommodityReturnAddress> implements CommodityReturnAddressService {

    @Resource
    CommodityReturnAddressMapper commodityReturnAddressMapper;
    @Override
    public CommodityReturnAddress get(Long organizationId) {
        QueryWrapper<CommodityReturnAddress> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",organizationId);
        CommodityReturnAddress commodityReturnAddress = commodityReturnAddressMapper.selectOne(queryWrapper);
        if (commodityReturnAddress==null){
            commodityReturnAddress=new CommodityReturnAddress();
            commodityReturnAddress.setOrganizationId(organizationId);
            commodityReturnAddressMapper.insert(commodityReturnAddress);
        }
        return commodityReturnAddress;
    }

}
