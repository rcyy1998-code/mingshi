package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroomWeeklyDay;
import com.yq.ms.entity.jw.JwClassroomWeeklyDayTime;
import com.yq.ms.mapper.jw.JwClassroomWeeklyDayMapper;
import com.yq.ms.mapper.jw.JwClassroomWeeklyDayTimeMapper;
import com.yq.ms.service.jw.JwClassroomWeeklyDayService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwClassroomWeeklyDayVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 教务-教室-每周-每日 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Service
@Transactional
public class JwClassroomWeeklyDayServiceImpl extends ServiceImpl<JwClassroomWeeklyDayMapper, JwClassroomWeeklyDay> implements JwClassroomWeeklyDayService {

    @Resource
    JwClassroomWeeklyDayMapper jwClassroomWeeklyDayMapper;
    @Resource
    JwClassroomWeeklyDayTimeMapper jwClassroomWeeklyDayTimeMapper;
    @Override
    public List<JwClassroomWeeklyDay> all(JwClassroomWeeklyDayVo vo) {
        QueryWrapper<JwClassroomWeeklyDay> queryWrapper=new QueryWrapper<>();
//        queryWrapper.eq("organization_id",vo.getOrganizationId());
        queryWrapper.eq("classroom_id",vo.getClassroomId());
        List<JwClassroomWeeklyDay> jwClassroomWeeklyDays = jwClassroomWeeklyDayMapper.selectList(queryWrapper);
        return jwClassroomWeeklyDays;
    }

    @Override
    public void update(JwClassroomWeeklyDay jwClassroomWeeklyDay) {
        if (jwClassroomWeeklyDay.getSksc()<30){
            throw new MyException("上课时长过短");
        }
        if (
                jwClassroomWeeklyDay.getSkkssj()==null ||
                jwClassroomWeeklyDay.getSkjssj()==null ||
                jwClassroomWeeklyDay.getSksc()==null ||
                jwClassroomWeeklyDay.getJgxxsj()==null){

            throw new MyException("参数错误");
        }
        JwClassroomWeeklyDay day = jwClassroomWeeklyDayMapper.selectById(jwClassroomWeeklyDay.getId());
        day.setSksjd(jwClassroomWeeklyDay.getSksjd());
        day.setSkkssj(jwClassroomWeeklyDay.getSkkssj());
        day.setSkjssj(jwClassroomWeeklyDay.getSkjssj());
        day.setSksc(jwClassroomWeeklyDay.getSksc());
        day.setJgxxsj(jwClassroomWeeklyDay.getJgxxsj());
        jwClassroomWeeklyDayMapper.updateById(day);

        //删除时间段
        jwClassroomWeeklyDayTimeMapper.deleteByClassroomId(day.getClassroomId(),day.getId());
        Integer i=0;
        Date skkssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+jwClassroomWeeklyDay.getSkkssj()+":00");
        Date skjssj = DateTimeUtil.toSimpleDateTime("2024-01-01 "+jwClassroomWeeklyDay.getSkjssj()+":00");
        Integer sksc = day.getSksc();
        Integer jgxxsj = day.getJgxxsj();
        while (i<100){
            i++;
            Date a=DateTimeUtil.laterDateTime(sksc,skkssj);
            JwClassroomWeeklyDayTime jwClassroomWeeklyDayTime=new JwClassroomWeeklyDayTime();
            jwClassroomWeeklyDayTime.setOrganizationId(day.getOrganizationId());
            jwClassroomWeeklyDayTime.setClassroomId(day.getClassroomId());
            jwClassroomWeeklyDayTime.setWeeklyDayId(day.getId());
            jwClassroomWeeklyDayTime.setSksjNumber(day.getSksjNumber());
            jwClassroomWeeklyDayTime.setSkkssj(skkssj);
            jwClassroomWeeklyDayTime.setSkjssj(a);
            jwClassroomWeeklyDayTime.setSksc(day.getSksc());
            jwClassroomWeeklyDayTime.setJgxxsj(day.getJgxxsj());
            jwClassroomWeeklyDayTimeMapper.insert(jwClassroomWeeklyDayTime);

            skkssj=DateTimeUtil.laterDateTime(jgxxsj,a);

            if (skkssj.compareTo(skjssj)==1 || skkssj.compareTo(skjssj)==0){
                break;
            }
        }
        if (i==100){
            throw new MyException("修改失败");
        }
    }
}
