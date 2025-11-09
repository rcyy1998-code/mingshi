package com.yq.ms.service.area.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.area.AreaArea;
import com.yq.ms.entity.area.AreaCity;
import com.yq.ms.entity.area.AreaProvince;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.area.AreaAreaMapper;
import com.yq.ms.mapper.area.AreaCityMapper;
import com.yq.ms.mapper.area.AreaProvinceMapper;
import com.yq.ms.service.area.AreaAreaService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 区域表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@Service
public class AreaAreaServiceImpl extends ServiceImpl<AreaAreaMapper, AreaArea> implements AreaAreaService {

    @Resource
    AreaAreaMapper areaAreaMapper;
    @Resource
    AreaProvinceMapper areaProvinceMapper;
    @Resource
    AreaCityMapper areaCityMapper;
    @Override
    public IPage<AreaArea> page(PageVo vo) {
        IPage<AreaArea> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<AreaArea> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("state",1);
        if (vo.getLike()!=null && !vo.equals("")){
            queryWrapper.like("name",vo.getLike());
        }
        if (vo.getParentId()!=null){
            queryWrapper.eq("pid",vo.getParentId());
        }
        areaAreaMapper.selectPage(iPage,queryWrapper);

        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Long pid = iPage.getRecords().get(i).getPid();
            AreaCity areaCity = areaCityMapper.selectById(pid);
            if (areaCity!=null){
                iPage.getRecords().get(i).setCityName(areaCity.getName());
            }
            AreaProvince areaProvince = areaProvinceMapper.selectById(areaCity.getPid());
            if (areaProvince!=null){
                iPage.getRecords().get(i).setProvinceName(areaProvince.getName());
            }
        }
        return iPage;
    }
}
