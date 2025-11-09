package com.yq.ms.service.dynamic.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.contestAndactivity.DynamicZhuanfaMessage;
import com.yq.ms.entity.dynamic.DynamicAddress;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.mapper.contestAndactivity.DynamicZhuanfaMessageMapper;
import com.yq.ms.mapper.dynamic.DynamicAddressMapper;
import com.yq.ms.mapper.dynamic.DynamicInformationMapper;
import com.yq.ms.service.dynamic.DynamicInformationService;
import com.yq.ms.vo.DynamicInformationVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 动态-动态信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-20
 */
@Service
public class DynamicInformationServiceImpl extends ServiceImpl<DynamicInformationMapper, DynamicInformation> implements DynamicInformationService {

    @Resource
    DynamicInformationMapper dynamicInformationMapper;
    @Resource
    DynamicAddressMapper dynamicAddressMapper;

    @Resource
    DynamicZhuanfaMessageMapper dynamicZhuanfaMessageMapper;

    @Override
    public IPage<DynamicInformation> page(DynamicInformationVo vo) {
        IPage<DynamicInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<DynamicInformation> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",vo.getType());
        queryWrapper.eq("audit_state",1);
        queryWrapper.orderByDesc("id");
        dynamicInformationMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }

    @Override
    public List<DynamicInformation> list(DynamicInformationVo vo) {
        IPage<DynamicInformation> iPage=new Page<>(1,5);
        QueryWrapper<DynamicInformation> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",vo.getType());
        queryWrapper.eq("dytj",1);
        queryWrapper.eq("audit_state",1);
        queryWrapper.orderByDesc("update_time");
        dynamicInformationMapper.selectPage(iPage,queryWrapper);
        return iPage.getRecords();
    }

    @Override
    public List<DynamicInformation> cxsclb() {
        List<DynamicInformation> cxsclb = dynamicInformationMapper.cxsclb(UserThreadLocal.get().getId());
        return cxsclb;
    }


    @Override
    public DynamicInformation get(Long id) {
        DynamicInformation dynamicInformation = dynamicInformationMapper.selectById(id);
        if (dynamicInformation==null){
            return null;
        }
        QueryWrapper<DynamicAddress> dynamicAddressQueryWrapper=new QueryWrapper<>();
        dynamicAddressQueryWrapper.eq("dynamic_id",dynamicInformation.getId());
        List<DynamicAddress> dynamicAddresses = dynamicAddressMapper.selectList(dynamicAddressQueryWrapper);
        dynamicInformation.setList(dynamicAddresses);

        dynamicInformationMapper.tjcksl(id);
        QueryWrapper<DynamicZhuanfaMessage> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("dynamic_id",dynamicInformation.getId());
        queryWrapper.eq("type", 2);
        Long aLong = dynamicZhuanfaMessageMapper.selectCount(queryWrapper);
        dynamicInformation.setDzsl(aLong);
        queryWrapper.eq("user_id", UserThreadLocal.get().getId());
        boolean exists = dynamicZhuanfaMessageMapper.exists(queryWrapper);
        dynamicInformation.setDz(exists?1:0);

        QueryWrapper<DynamicZhuanfaMessage> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("dynamic_id",dynamicInformation.getId());
        queryWrapper1.eq("type", 3);
        Long aLong1 = dynamicZhuanfaMessageMapper.selectCount(queryWrapper1);
        dynamicInformation.setScsl(aLong1);
        queryWrapper1.eq("user_id", UserThreadLocal.get().getId());
        boolean exists1 = dynamicZhuanfaMessageMapper.exists(queryWrapper1);
        dynamicInformation.setSc(exists1?1:0);
        return dynamicInformation;
    }

    @Override
    public void tjzfsl(DynamicInformationVo vo) {
        dynamicInformationMapper.tjzfsl(vo.getId());
    }
    @Override
    public void tjcksl(DynamicInformationVo vo) {
        dynamicInformationMapper.tjcksl(vo.getId());
    }

}
