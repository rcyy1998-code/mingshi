package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.contestAndactivity.*;
import com.yq.ms.entity.contestAndactivity.model.AttendanceModel;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.contestAndactivity.*;
import com.yq.ms.service.contestAndactivity.FractionService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * <p>
 * 打分详情表（多次打分） 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class FractionServiceImpl extends ServiceImpl<FractionMapper, Fraction> implements FractionService {
    @Resource
    FractionMapper fractionMapper;
    @Resource
    RegistrationCompetitionPointMapper registrationCompetitionPointMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    RegistrationGroupMapper registrationGroupMapper;
    @Resource
    GroupCategoryMapper groupCategoryMapper;
    @Override
    public Map pages(EventDynamicsModel vo) {
        User user = UserThreadLocal.get();
        Map map =  new HashMap();
        vo.setCreateUserId(user.getId());
        IPage<Fraction> pageOne = new Page<>(vo.getPage(),vo.getSize());
        String strDateTime3 = DateTimeUtil.getStrDateTime3(new Date());
        pageOne =  fractionMapper.pages(pageOne,vo,strDateTime3);
        map.put("pageOne",pageOne);
        return map;
    }


    @Override
    public List<Judges> pagesList() {
        String strDateTime3 = DateTimeUtil.getStrDateTime3(new Date());
        List<Judges> judges = fractionMapper.pagesList(UserThreadLocal.get().getId(), strDateTime3);
        if (judges.size()>0){
            for (Judges judges1 : judges) {
                RegistrationCompetitionPoint point = registrationCompetitionPointMapper.selectById(judges1.getContestExtendId());
                Contest contest = contestMapper.selectById(point.getContestId());
                judges1.setPointName(point.getPointName());
                judges1.setContestName(contest.getContestName());
                judges1.setImg(contest.getExportUrl());
                RegistrationGroup registrationGroup = registrationGroupMapper.selectById(judges1.getRegistrationGroupId());
                judges1.setRegistrationGroupName(registrationGroup.getGroupName());
                if (!Objects.isNull(judges1.getRegistrationGroupTypeId())){
                    GroupCategory groupCategory = groupCategoryMapper.selectById(judges1.getRegistrationGroupTypeId());
                    judges1.setRegistrationGroupTypeName(groupCategory.getCategoryName());
                }
            }
        }
        return judges;
    }
}
