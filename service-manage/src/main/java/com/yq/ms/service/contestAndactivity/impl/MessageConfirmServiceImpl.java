package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.MessageConfirm;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.MessageConfirmMapper;
import com.yq.ms.service.contestAndactivity.MessageConfirmService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * <p>
 * 用户确认表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class MessageConfirmServiceImpl extends ServiceImpl<MessageConfirmMapper, MessageConfirm> implements MessageConfirmService {
    @Resource
    MessageConfirmMapper messageConfirmMapper;

    @Override
    public IPage<MessageConfirm> pages(EventDynamicsModel model) {
        IPage<MessageConfirm> page =  new Page<>(model.getPage(),model.getSize());
        QueryWrapper<MessageConfirm> wrapper = new QueryWrapper<>();
        wrapper.eq("contest_extend_id",model.getContestExtendId());
        wrapper.eq("is_confirm",1);
        if (!Objects.isNull(model.getUserName())&&!"".equals(model.getUserName()));
        wrapper.like("username",model.getUserName());
        if (!Objects.isNull(model.getPhone())&&!"".equals(model.getPhone()));
        wrapper.like("phone",model.getPhone());
        page =  messageConfirmMapper.selectPage(page,wrapper);
        return page;
    }
}
