package com.yq.ms.service.basics.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.basics.BasicsConfigurationMessage;
import com.yq.ms.mapper.basics.BasicsConfigurationMessageMapper;
import com.yq.ms.service.basics.BasicsConfigurationMessageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.management.Query;

/**
 * <p>
 * 基础信息-配置信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Service
@Transactional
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

    @Override
    public void update(BasicsConfigurationMessage type) {
        BasicsConfigurationMessage basicsConfigurationMessage = basicsConfigurationMessageMapper.selectById(type.getId());
        basicsConfigurationMessage.setV1(type.getV1());
        basicsConfigurationMessage.setV2(type.getV2());
        basicsConfigurationMessage.setV3(type.getV3());
        basicsConfigurationMessage.setV4(type.getV4());
        basicsConfigurationMessage.setV5(type.getV5());
        basicsConfigurationMessage.setDetails(type.getDetails());
        basicsConfigurationMessageMapper.updateById(basicsConfigurationMessage);
    }
}
