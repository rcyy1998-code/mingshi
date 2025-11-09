package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.basics.BasicsBanner;
import com.yq.ms.mapper.basics.BasicsBannerMapper;
import com.yq.ms.service.basics.BasicsBannerService;
import com.yq.ms.vo.BasicsBannerVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 基础信息-banner 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Service
public class BasicsBannerServiceImpl extends ServiceImpl<BasicsBannerMapper, BasicsBanner> implements BasicsBannerService {

    @Resource
    BasicsBannerMapper basicsBannerMapper;
    @Override
    public IPage<BasicsBanner> page(BasicsBannerVo pageVo) {
        IPage<BasicsBanner> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        basicsBannerMapper.page(iPage,pageVo);
        return iPage;
    }
}
