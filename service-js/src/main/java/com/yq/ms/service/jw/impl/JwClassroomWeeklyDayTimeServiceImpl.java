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
}
