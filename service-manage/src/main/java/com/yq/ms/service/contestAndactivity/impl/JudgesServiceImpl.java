package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.Judges;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.JudgesMapper;
import com.yq.ms.service.contestAndactivity.JudgesService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 评委打分创建表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class JudgesServiceImpl extends ServiceImpl<JudgesMapper, Judges> implements JudgesService {
    @Resource
    JudgesMapper judgesMapper;
    @Override
    public IPage<Judges> pageCup(EventDynamicsModel model) {
        IPage<Judges> page = new Page<>(model.getPage(),model.getSize());
        page =  judgesMapper.pageCup(page,model);
        return page;
    }

    @Override
    public Page<Judges> selpage(EventDynamicsModel judges) {
        Page<Judges> page = new Page<>(judges.getPage(),judges.getSize());
        page = judgesMapper.selpage(page,judges);
        return page;
    }
}
