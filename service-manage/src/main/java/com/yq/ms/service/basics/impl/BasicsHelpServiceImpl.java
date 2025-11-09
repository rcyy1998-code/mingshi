package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.basics.BasicsHelp;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.mapper.basics.BasicsHelpMapper;
import com.yq.ms.service.basics.BasicsHelpService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 基础信息-帮助 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Service
@Transactional
public class BasicsHelpServiceImpl extends ServiceImpl<BasicsHelpMapper, BasicsHelp> implements BasicsHelpService {

    @Resource
    BasicsHelpMapper basicsHelpMapper;

    @Override
    public void add(BasicsHelp basicsHelp) {
        basicsHelpMapper.insert(basicsHelp);
    }

    @Override
    public void delete(BasicsHelp basicsHelp) {
        basicsHelpMapper.deleteById(basicsHelp.getId());
    }

    @Override
    public void update(BasicsHelp basicsHelp) {
        BasicsHelp help = basicsHelpMapper.selectById(basicsHelp.getId());
        help.setTitle(basicsHelp.getTitle());
        help.setDetails(basicsHelp.getDetails());
        basicsHelpMapper.updateById(help);
    }

    @Override
    public IPage<BasicsHelp> page(PageVo pageVo) {
        IPage<BasicsHelp> iPage=new Page<>(pageVo.getPage(), pageVo.getSize());
        QueryWrapper<BasicsHelp> queryWrapper=new QueryWrapper<>();
        basicsHelpMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
