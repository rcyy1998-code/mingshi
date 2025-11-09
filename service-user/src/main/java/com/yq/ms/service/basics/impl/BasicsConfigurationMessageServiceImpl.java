package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.basics.BasicsConfigurationMessage;
import com.yq.ms.mapper.basics.BasicsConfigurationMessageMapper;
import com.yq.ms.service.basics.BasicsConfigurationMessageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 基础信息-配置信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Service
public class BasicsConfigurationMessageServiceImpl extends ServiceImpl<BasicsConfigurationMessageMapper, BasicsConfigurationMessage> implements BasicsConfigurationMessageService {

    @Resource
    BasicsConfigurationMessageMapper basicsConfigurationMessageMapper;
    @Override
    public BasicsConfigurationMessage byType(Integer type) {
        QueryWrapper<BasicsConfigurationMessage> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",type);
        BasicsConfigurationMessage basicsConfigurationMessage = basicsConfigurationMessageMapper.selectOne(queryWrapper);
        return basicsConfigurationMessage;
    }
}
