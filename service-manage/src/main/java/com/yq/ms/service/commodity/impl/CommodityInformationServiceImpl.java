package com.yq.ms.service.commodity.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.CommodityInformationDto;
import com.yq.ms.entity.commodity.CommodityDirectory;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.commodity.CommoditySpecifications;
import com.yq.ms.entity.order.OrderDetails;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.commodity.CommodityDirectoryMapper;
import com.yq.ms.mapper.commodity.CommodityInformationMapper;
import com.yq.ms.mapper.commodity.CommoditySpecificationsMapper;
import com.yq.ms.mapper.order.OrderDetailsMapper;
import com.yq.ms.service.commodity.CommodityInformationService;
import com.yq.ms.utils.UniqueUtil;
import com.yq.ms.vo.CommodityInformationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 商品-商品信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-11
 */
@Service
@Transactional
public class CommodityInformationServiceImpl extends ServiceImpl<CommodityInformationMapper, CommodityInformation> implements CommodityInformationService {

    @Resource
    CommodityInformationMapper commodityInformationMapper;
    @Resource
    CommodityDirectoryMapper commodityDirectoryMapper;
    @Resource
    CommoditySpecificationsMapper commoditySpecificationsMapper;
    @Resource
    OrderDetailsMapper orderDetailsMapper;
    @Override
    public void add(CommodityInformation commodityInformation) {

        QueryWrapper<CommodityInformation> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",commodityInformation.getType());
        //queryWrapper.eq("type_id",commodityInformation.getTypeId());
        queryWrapper.eq("dl_id",commodityInformation.getDlId());
        queryWrapper.eq("zy_id",commodityInformation.getZyId());
        queryWrapper.eq("name",commodityInformation.getName());
        queryWrapper.eq("audit_state",1);
        queryWrapper.eq("newest",1);
        boolean equals = commodityInformationMapper.equals(queryWrapper);
        if (equals){
            throw new MyException("名称重复");
        }
        if (commodityInformation.getYf()==null){
            commodityInformation.setYf(new BigDecimal(0));
        }
        commodityInformation.setAuditState(0);
        commodityInformation.setNewest(1);
        commodityInformation.setUniqueId(UniqueUtil.generateNo());
        commodityInformationMapper.insert(commodityInformation);
        if (commodityInformation.getList1()!=null){
            for (int i = 0; i < commodityInformation.getList1().size(); i++) {
                CommodityDirectory commodityDirectory = commodityInformation.getList1().get(i);
                commodityDirectory.setCommodityId(commodityInformation.getId());
                commodityDirectoryMapper.insert(commodityDirectory);
            }
        }
        if (commodityInformation.getList2()!=null){
            BigDecimal o=new BigDecimal(99999999);
            BigDecimal c=new BigDecimal(99999999);
            for (int i = 0; i < commodityInformation.getList2().size(); i++) {
                CommoditySpecifications commoditySpecifications = commodityInformation.getList2().get(i);
                commoditySpecifications.setCommodityId(commodityInformation.getId());
                commoditySpecifications.setNumberFreeze(0);
                commoditySpecificationsMapper.insert(commoditySpecifications);
                if (c.compareTo(commoditySpecifications.getCurrentPrice())==-1){
                    c=commoditySpecifications.getCurrentPrice();
                    o=commoditySpecifications.getOriginalPrice();
                }
            }

            commodityInformation.setOriginalPrice(o);
            commodityInformation.setCurrentPrice(c);
            commodityInformationMapper.updateById(commodityInformation);
        }else {
            commodityInformation.setOriginalPrice(new BigDecimal(0));
            commodityInformation.setCurrentPrice(new BigDecimal(0));
            commodityInformationMapper.updateById(commodityInformation);
        }



    }

    @Override
    public void update(CommodityInformation commodityInformation) {
        Long id = commodityInformation.getId();
        QueryWrapper<CommodityInformation> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("type",commodityInformation.getType());
        queryWrapper.eq("type_id",commodityInformation.getTypeId());
        queryWrapper.eq("dl_id",commodityInformation.getDlId());
        queryWrapper.eq("zy_id",commodityInformation.getZyId());
        queryWrapper.eq("name",commodityInformation.getName());
        queryWrapper.eq("audit_state",1);
        queryWrapper.eq("newest",1);
        queryWrapper.notIn("id",commodityInformation.getId());
        boolean equals = commodityInformationMapper.equals(queryWrapper);
        if (equals){
            throw new MyException("名称重复");
        }
        CommodityInformation o = commodityInformationMapper.selectById(commodityInformation.getId());
        QueryWrapper<CommodityInformation> oq=new QueryWrapper<>();
        oq.eq("unique_id",o.getUniqueId());
        oq.in("audit_state",0,2);
//        oq.eq("newest",0);
        CommodityInformation commodityInformation1 = commodityInformationMapper.selectOne(oq);
        if (commodityInformation1!=null){
            commodityInformationMapper.sc(commodityInformation1.getId());
        }
        if (commodityInformation.getYf()==null){
            commodityInformation.setYf(new BigDecimal(0));
        }
        commodityInformation.setId(null);
        commodityInformation.setAuditState(0);
        commodityInformation.setNewest(0);
        commodityInformation.setUniqueId(o.getUniqueId());
        commodityInformationMapper.insert(commodityInformation);

        if (o.getType()==1 || o.getType()==2){
            QueryWrapper<CommoditySpecifications> commoditySpecificationsQueryWrapper=new QueryWrapper<>();
            commoditySpecificationsQueryWrapper.eq("commodity_id",id);
            List<CommoditySpecifications> commoditySpecifications = commoditySpecificationsMapper.selectList(commoditySpecificationsQueryWrapper);
            for (int i = 0; i < commoditySpecifications.size(); i++) {
                CommoditySpecifications commoditySpecifications1 = commoditySpecifications.get(i);
                commoditySpecifications1.setId(null);
                commoditySpecifications1.setCommodityId(commodityInformation.getId());
                commoditySpecificationsMapper.insert(commoditySpecifications1);
            }
        }else {
            QueryWrapper<CommodityDirectory> commoditySpecificationsQueryWrapper=new QueryWrapper<>();
            commoditySpecificationsQueryWrapper.eq("commodity_id",id);
            List<CommodityDirectory> commodityDirectories = commodityDirectoryMapper.selectList(commoditySpecificationsQueryWrapper);
            for (int i = 0; i < commodityDirectories.size(); i++) {
                CommodityDirectory commodityDirectory = commodityDirectories.get(i);
                commodityDirectory.setId(null);
                commodityDirectory.setCommodityId(commodityInformation.getId());
                commodityDirectoryMapper.insert(commodityDirectory);
            }
        }

    }

    @Override
    public void delete(CommodityInformation commodityInformation) {
        CommodityInformation information = commodityInformationMapper.selectById(commodityInformation.getId());

        QueryWrapper<CommodityInformation> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.eq("unique_id",information.getUniqueId());
        commodityInformationMapper.delete(queryWrapper1);
    }

    @Override
    public void audit(CommodityInformation commodityInformation) {
        CommodityInformation information = commodityInformationMapper.selectById(commodityInformation.getId());
        if (information!=null){
            QueryWrapper<CommodityInformation> queryWrapper=new QueryWrapper<>();
            queryWrapper.eq("type",commodityInformation.getType());
            queryWrapper.eq("type_id",commodityInformation.getTypeId());
            queryWrapper.eq("dl_id",commodityInformation.getDlId());
            queryWrapper.eq("zy_id",commodityInformation.getZyId());
            queryWrapper.eq("name",commodityInformation.getName());
            queryWrapper.eq("audit_state",1);
            queryWrapper.eq("newest",1);
            queryWrapper.notIn("unique_id",information.getUniqueId());
            boolean equals = commodityInformationMapper.equals(queryWrapper);
            if (equals){
                throw new MyException("名称重复");
            }
            information.setAuditTime(new Date());
            information.setAuditUserId(UserThreadLocal.get().getId());
            information.setAuditState(commodityInformation.getAuditState());
            information.setAuditExplain(commodityInformation.getAuditExplain());


            if (commodityInformation.getAuditState()==1){
                //审核通过
                QueryWrapper<CommodityInformation> oq=new QueryWrapper<>();
                oq.eq("unique_id",information.getUniqueId());
                oq.eq("newest",1);
                oq.eq("audit_state",1);
                CommodityInformation information1 = commodityInformationMapper.selectOne(oq);
                if (information1==null){
                    information.setNewest(1);
                    commodityInformationMapper.updateById(information);
                }else {
                    commodityInformationMapper.sc(information.getId());

                    information.setId(information1.getId());
                    information.setCreateTime(information1.getCreateTime());
                    information.setNewest(1);
                    commodityInformationMapper.updateById(information);
                }
            }else {
                commodityInformationMapper.updateById(information);
            }
        }
    }

    @Override
    public IPage<CommodityInformation> page(CommodityInformationVo vo) {
        IPage<CommodityInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        commodityInformationMapper.page(iPage,vo);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            iPage.getRecords().get(i).setAuditState(iPage.getRecords().get(i).getShzt());
            iPage.getRecords().get(i).setAuditExplain(iPage.getRecords().get(i).getAuditExplain());
            iPage.getRecords().get(i).setAuditTime(iPage.getRecords().get(i).getAuditTime());
            Long glId = orderDetailsMapper.count(iPage.getRecords().get(i).getId());
            iPage.getRecords().get(i).setGmrs(glId);
        }
        return iPage;
    }

    @Override
    public List<CommodityInformationDto> dlzb1() {
        List<CommodityInformationDto> dlzb = commodityInformationMapper.dlzb1(UserThreadLocal.get().getOrganizationId());
        Integer n=0;
        for (int i = 0; i < dlzb.size(); i++) {
            Integer number = dlzb.get(i).getNumber();
            n+=number;
        }
        for (int i = 0; i < dlzb.size(); i++) {
            dlzb.get(i).setZrs(n);
            if (n==0){
                dlzb.get(i).setBl(0);
            }else{
                dlzb.get(i).setBl(dlzb.get(i).getNumber()/dlzb.get(i).getZrs());
            }

        }
        return dlzb;
    }

    @Override
    public List<CommodityInformationDto> dlzb2() {
        List<CommodityInformationDto> dlzb = commodityInformationMapper.dlzb2(UserThreadLocal.get().getOrganizationId());

        return dlzb;
    }

    @Override
    public List<CommodityInformationDto> dlzb3(CommodityInformationVo vo) {
        List<CommodityInformationDto> dlzb = commodityInformationMapper.dlzb3(UserThreadLocal.get().getOrganizationId(),vo.getDlId(),vo.getZyId());
        return dlzb;
    }

    @Override
    public List<CommodityInformationDto> dlzb4(CommodityInformationVo vo) {
        List<CommodityInformationDto> dlzb = commodityInformationMapper.dlzb4(UserThreadLocal.get().getOrganizationId(),vo.getTeacherId());
        return dlzb;
    }
}
