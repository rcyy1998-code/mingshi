package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.basics.BasicsBanner;
import com.yq.ms.mapper.basics.BasicsBannerMapper;
import com.yq.ms.service.basics.BasicsBannerService;
import com.yq.ms.vo.BasicsBannerVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
@Transactional
public class BasicsBannerServiceImpl extends ServiceImpl<BasicsBannerMapper, BasicsBanner> implements BasicsBannerService {

    @Resource
    BasicsBannerMapper basicsBannerMapper;
    @Override
    public void add(BasicsBanner basicsBanner) {
        basicsBannerMapper.insert(basicsBanner);
    }

    @Override
    public void delete(BasicsBanner basicsBanner) {
        basicsBannerMapper.deleteById(basicsBanner.getId());
    }

    @Override
    public void update(BasicsBanner basicsBanner) {
        BasicsBanner banner = basicsBannerMapper.selectById(basicsBanner.getId());
        banner.setImg(basicsBanner.getImg());
        banner.setName(basicsBanner.getName());
        banner.setWz(basicsBanner.getWz());
        banner.setGlType(basicsBanner.getGlType());
        banner.setGlId(basicsBanner.getGlId());
        banner.setBeginTime(basicsBanner.getBeginTime());
        banner.setOverTime(basicsBanner.getOverTime());
        basicsBannerMapper.updateById(banner);
    }

    @Override
    public IPage<BasicsBanner> page(BasicsBannerVo pageVo) {
        IPage<BasicsBanner> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        basicsBannerMapper.page(iPage,pageVo);
        return iPage;
    }
}
