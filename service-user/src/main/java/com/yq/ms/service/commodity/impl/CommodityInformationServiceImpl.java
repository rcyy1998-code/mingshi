package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityDirectory;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.mapper.commodity.CommodityDirectoryMapper;
import com.yq.ms.mapper.commodity.CommodityInformationMapper;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.service.commodity.CommodityInformationService;
import com.yq.ms.utils.UniqueUtil;
import com.yq.ms.vo.CommodityInformationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * 商品-商品信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommodityInformationServiceImpl extends ServiceImpl<CommodityInformationMapper, CommodityInformation> implements CommodityInformationService {

    @Resource
    CommodityInformationMapper commodityInformationMapper;
    @Override
    public IPage<CommodityInformation> page(CommodityInformationVo vo) {
        vo.setAuditState(1);
        vo.setUserId(UserThreadLocal.get().getId());
        IPage<CommodityInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        commodityInformationMapper.pageYh(iPage,vo);
        return iPage;
    }
}
