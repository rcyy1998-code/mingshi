package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.contestAndactivity.AddressMerit;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.Merit;
import com.yq.ms.entity.contestAndactivity.RegistrationCompetitionPoint;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.mapper.contestAndactivity.AddressMeritMapper;
import com.yq.ms.mapper.contestAndactivity.ContestMapper;
import com.yq.ms.mapper.contestAndactivity.MeritMapper;
import com.yq.ms.mapper.contestAndactivity.RegistrationCompetitionPointMapper;
import com.yq.ms.service.contestAndactivity.MeritService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 奖状创建表 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class MeritServiceImpl extends ServiceImpl<MeritMapper, Merit> implements MeritService {
    @Resource
    MeritMapper meritMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    AddressMeritMapper addressMeritMapper;
    @Override
    public IPage<Merit> pageToMerit(EventDynamicsModel model) {
        IPage<Merit> page =new Page<>(model.getPage(),model.getSize());
        page =  meritMapper.pageToMerit(page,model);
        if (!page.getRecords().isEmpty()){
            for (Merit record : page.getRecords()) {
                if (record.getContestType()==1){
                    Contest contest = contestMapper.selectById(record.getContestId());
                    Contest contest1 = contestMapper.selectById(contest.getParentId());
                    record.setOneContestId(contest1.getId());
                }
            }
        }
        return page;
    }

    @Override
    public Merit detail(Long id) {
        Merit merit = meritMapper.selectById(id);
        Contest contest = contestMapper.selectById(merit.getContestId());
        merit.setContestName(contest.getContestName());
        RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectById(merit.getContestExtendId());
        merit.setPointName(point.getPointName());
//        if (merit.getContestType()==1){
//            Contest contest1 = contestMapper.selectById(merit.getContestAssociation());
//            merit.setContestAssociationName(contest1.getContestName());
//        }
        List<AddressMerit> meritId = addressMeritMapper.selectList(new QueryWrapper<AddressMerit>()
                .eq("merit_id", merit.getId()));
        merit.setAddressMerits(meritId);
        return merit;
    }
}
