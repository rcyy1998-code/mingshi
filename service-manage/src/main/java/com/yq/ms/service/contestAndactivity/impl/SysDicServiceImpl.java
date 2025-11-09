package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.SysDicData;
import com.yq.ms.mapper.contestAndactivity.SysDicDataMapper;
import com.yq.ms.mapper.contestAndactivity.SysDicMapper;
import com.yq.ms.service.contestAndactivity.SysDicDataService;
import com.yq.ms.service.contestAndactivity.SysDicService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 字典库 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class SysDicServiceImpl extends ServiceImpl<SysDicMapper, SysDic> implements SysDicService {
    @Resource
    SysDicMapper sysDicMapper;
    @Resource
    SysDicDataMapper sysDicDataMapper;
    @Override
    public IPage<SysDic> selectPage(PageVo pageVo) {
        IPage<SysDic> page =  new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<SysDic> wrapper = new QueryWrapper<>();
        if (!Objects.isNull(pageVo.getLike())&&!"".equals(pageVo.getLike()))
        wrapper.like("entry_str",pageVo.getLike());
        if (!Objects.isNull(pageVo.getOverTime())&&!"".equals(pageVo.getOverTime()))
        wrapper.lt("create_time",pageVo.getOverTime());
        if (!Objects.isNull(pageVo.getBeginTime())&&!"".equals(pageVo.getBeginTime()))
        wrapper.gt("create_time",pageVo.getBeginTime());
        if (pageVo.getType()==0)
            wrapper.in("user_type",0,2);
        else
            wrapper.in("user_type",1,2);
        wrapper.orderByAsc("sort_num");
        page = sysDicMapper.selectPage(page,wrapper);
        for (SysDic record : page.getRecords()) {
                List<SysDicData> sysDicData = sysDicDataMapper.selectList(new QueryWrapper<SysDicData>()
                        .eq("dic_id", record.getId())
                        .orderByAsc("sort_num")
                );
            record.setChildren(sysDicData);

        }
        return page;
    }
}
