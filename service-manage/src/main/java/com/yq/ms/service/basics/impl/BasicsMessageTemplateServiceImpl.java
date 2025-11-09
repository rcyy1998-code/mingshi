package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.basics.BasicsMessageTemplate;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.basics.BasicsMessageTemplateMapper;
import com.yq.ms.service.basics.BasicsMessageTemplateService;
import com.yq.ms.vo.BasicsMessageTemplateVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 消息模版 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Service
@Transactional
public class BasicsMessageTemplateServiceImpl extends ServiceImpl<BasicsMessageTemplateMapper, BasicsMessageTemplate> implements BasicsMessageTemplateService {

    @Resource
    BasicsMessageTemplateMapper basicsMessageTemplateMapper;
    @Override
    public IPage<BasicsMessageTemplate> page(BasicsMessageTemplateVo vo) {
        IPage<BasicsMessageTemplate> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<BasicsMessageTemplate> queryWrapper=new QueryWrapper<>();
        if (vo.getType()!=null){
            queryWrapper.eq("type",vo.getType());
        }
        if (vo.getFsdx()!=null){
            queryWrapper.eq("fsdx",vo.getFsdx());
        }
        basicsMessageTemplateMapper.selectPage(iPage,queryWrapper);

        return iPage;
    }
}
