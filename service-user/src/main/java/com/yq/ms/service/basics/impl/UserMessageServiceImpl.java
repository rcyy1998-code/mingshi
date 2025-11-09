package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.basics.UserMessage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.basics.UserMessageMapper;
import com.yq.ms.service.basics.UserMessageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 用户-消息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-09-21
 */
@Service
@Transactional
public class UserMessageServiceImpl extends ServiceImpl<UserMessageMapper, UserMessage> implements UserMessageService {

    @Resource
    UserMessageMapper userMessageMapper;

    @Override
    public IPage<UserMessage> page(PageVo vo) {
        Long userId = UserThreadLocal.get().getId();
        IPage<UserMessage> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<UserMessage> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("user_id",userId);
        queryWrapper.orderByDesc("id");
        userMessageMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
