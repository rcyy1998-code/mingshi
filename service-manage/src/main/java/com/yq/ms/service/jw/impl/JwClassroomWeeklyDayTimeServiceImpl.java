package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.JwClassroomWeeklyDayTime;
import com.yq.ms.mapper.jw.JwClassroomWeeklyDayTimeMapper;
import com.yq.ms.service.jw.JwClassroomWeeklyDayTimeService;
import com.yq.ms.utils.DateTimeUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-教室-每周-每日-排课安排 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Service
@Transactional
public class JwClassroomWeeklyDayTimeServiceImpl extends ServiceImpl<JwClassroomWeeklyDayTimeMapper, JwClassroomWeeklyDayTime> implements JwClassroomWeeklyDayTimeService {

    @Resource
    JwClassroomWeeklyDayTimeMapper jwClassroomWeeklyDayTimeMapper;
    @Override
    public void delete(Long id) {
        jwClassroomWeeklyDayTimeMapper.deleteById(id);
    }

    @Override
    public void update(JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime) {

        JwClassroomWeeklyDayTime time = jwClassroomWeeklyDayTimeMapper.selectById(jwClassroomWeeklyDayTime.getId());
        time.setSkkssj(jwClassroomWeeklyDayTime.getSkkssj());
        time.setSkjssj(DateTimeUtil.laterDateTime(jwClassroomWeeklyDayTime.getJgxxsj(),jwClassroomWeeklyDayTime.getSkjssj()));
        Long cxsfcf = jwClassroomWeeklyDayTimeMapper.cxsfcf(time);
        if (cxsfcf.compareTo(new Long(0))==1){
            throw new MyException("时间段重复");
        }
        time.setSkjssj(jwClassroomWeeklyDayTime.getSkjssj());
        time.setJgxxsj(jwClassroomWeeklyDayTime.getJgxxsj());
        time.setSksc(jwClassroomWeeklyDayTime.getSksc());
        jwClassroomWeeklyDayTimeMapper.updateById(time);

    }

    @Override
    public List<JwClassroomWeeklyDayTime> all(JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime) {
        QueryWrapper<JwClassroomWeeklyDayTime> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",jwClassroomWeeklyDayTime.getOrganizationId());
        queryWrapper.eq("classroom_id",jwClassroomWeeklyDayTime.getClassroomId());
        queryWrapper.eq("weekly_day_id",jwClassroomWeeklyDayTime.getWeeklyDayId());
        List<JwClassroomWeeklyDayTime> jwClassroomWeeklyDayTimes = jwClassroomWeeklyDayTimeMapper.selectList(queryWrapper);
        return jwClassroomWeeklyDayTimes;
    }
}
