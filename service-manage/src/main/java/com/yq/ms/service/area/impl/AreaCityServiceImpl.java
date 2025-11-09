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
import com.yq.ms.service.area.AreaCityService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 城市表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-01-30
 */
@Service
public class AreaCityServiceImpl extends ServiceImpl<AreaCityMapper, AreaCity> implements AreaCityService {

    @Resource
    AreaCityMapper areaCityMapper;
    @Resource
    AreaProvinceMapper areaProvinceMapper;
    @Override
    public IPage<AreaCity> page(PageVo vo) {
        IPage<AreaCity> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<AreaCity> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("state",1);
        if (vo.getLike()!=null && !vo.equals("")){
            queryWrapper.like("name",vo.getLike());
        }
        if (vo.getParentId()!=null){
            queryWrapper.eq("pid",vo.getParentId());
        }
        areaCityMapper.selectPage(iPage,queryWrapper);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            Long pid = iPage.getRecords().get(i).getPid();
            AreaProvince areaProvince = areaProvinceMapper.selectById(pid);
            if (areaProvince!=null){
                iPage.getRecords().get(i).setProvinceName(areaProvince.getName());
            }
        }
        return iPage;
    }
}
