package com.yq.ms.service.dynamic.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.dynamic.DynamicAddress;
import com.yq.ms.entity.dynamic.DynamicInformation;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.dynamic.DynamicAddressMapper;
import com.yq.ms.mapper.dynamic.DynamicInformationMapper;
import com.yq.ms.service.dynamic.DynamicInformationService;
import com.yq.ms.utils.UniqueUtil;
import com.yq.ms.vo.DynamicInformationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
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
@Transactional
public class DynamicInformationServiceImpl extends ServiceImpl<DynamicInformationMapper, DynamicInformation> implements DynamicInformationService {

    @Resource
    DynamicInformationMapper dynamicInformationMapper;
    @Resource
    DynamicAddressMapper dynamicAddressMapper;

    @Override
    public void add(DynamicInformation dynamicInformation) {
        dynamicInformation.setCreateUserId(UserThreadLocal.get().getId());
        dynamicInformation.setAuditState(0);
        dynamicInformation.setNewest(0);
        dynamicInformation.setUniqueId(UniqueUtil.generateNo());
        dynamicInformation.setZfcs(0);
        dynamicInformation.setCkcs(0);
        dynamicInformationMapper.insert(dynamicInformation);
        for (int i = 0; i < dynamicInformation.getList().size(); i++) {
            DynamicAddress dynamicAddress = dynamicInformation.getList().get(i);
            dynamicAddress.setDynamicId(dynamicInformation.getId());
            dynamicAddressMapper.insert(dynamicAddress);
        }
    }

    @Override
    public void update(DynamicInformation dynamicInformation) {
        DynamicInformation d = dynamicInformationMapper.selectById(dynamicInformation.getId());

        QueryWrapper<DynamicInformation> oq=new QueryWrapper<>();
        oq.eq("unique_id",d.getUniqueId());
        oq.eq("newest",0);
        DynamicInformation dynamicInformation1 = dynamicInformationMapper.selectOne(oq);
        if (dynamicInformation1!=null){
            dynamicInformationMapper.sc(dynamicInformation1.getId());
            dynamicInformationMapper.sc1(dynamicInformation1.getId());
        }

        dynamicInformation.setId(null);
        dynamicInformation.setUniqueId(d.getUniqueId());
        dynamicInformation.setAuditState(0);
        dynamicInformation.setNewest(0);
        dynamicInformation.setOrganizationId(d.getOrganizationId());
        dynamicInformation.setZfcs(0);
        dynamicInformation.setCkcs(0);
        dynamicInformationMapper.insert(dynamicInformation);

        for (int i = 0; i < dynamicInformation.getList().size(); i++) {
            DynamicAddress dynamicAddress = dynamicInformation.getList().get(i);
            dynamicAddress.setDynamicId(dynamicInformation.getId());
            dynamicAddressMapper.insert(dynamicAddress);
        }
    }

    @Override
    public void delete(DynamicInformation dynamicInformation) {
        dynamicInformationMapper.deleteById(dynamicInformation.getId());
    }

    @Override
    public void audit(DynamicInformation dynamicInformation) {
        DynamicInformation information = dynamicInformationMapper.selectById(dynamicInformation);
        information.setAuditTime(new Date());
        information.setAuditUserId(UserThreadLocal.get().getId());
        information.setAuditState(dynamicInformation.getAuditState());
        information.setAuditExplain(dynamicInformation.getAuditExplain());
        if (dynamicInformation.getAuditState()==1){
            QueryWrapper<DynamicInformation> oq=new QueryWrapper<>();
            oq.eq("unique_id",information.getUniqueId());
            oq.eq("newest",1);
            DynamicInformation dynamicInformation1 = dynamicInformationMapper.selectOne(oq);

            if (dynamicInformation1==null){
                information.setNewest(1);
                dynamicInformationMapper.updateById(information);
            }else {
                dynamicInformationMapper.sc(dynamicInformation1.getId());
                dynamicInformationMapper.sc1(dynamicInformation1.getId());

                information.setId(dynamicInformation1.getId());
                information.setCreateTime(dynamicInformation1.getCreateTime());
                information.setNewest(1);
                dynamicInformationMapper.updateById(information);
            }
        }else {

            dynamicInformationMapper.updateById(information);
        }
    }

    @Override
    public IPage<DynamicInformation> page(DynamicInformationVo vo) {
        IPage<DynamicInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        QueryWrapper<DynamicInformation> queryWrapper=new QueryWrapper<>();
        if (vo.getDytj()!=null){
            queryWrapper.eq("dytj",vo.getDytj());
        }
        if (vo.getType()!=null){
            queryWrapper.eq("type",vo.getType());
        }
        if (vo.getName()!=null && !vo.getName().equals("")){
            queryWrapper.like("name",vo.getName());
        }
        if (vo.getAuditState()!=null && vo.getAuditState()==0){
//            queryWrapper.eq("audit_state",0);
        }
        if (vo.getAuditState()!=null && vo.getAuditState()==1){
            queryWrapper.eq("audit_state",1);
        }
        queryWrapper.orderByDesc("id");
        dynamicInformationMapper.selectPage(iPage,queryWrapper);
        return iPage;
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
        return dynamicInformation;
    }
}
