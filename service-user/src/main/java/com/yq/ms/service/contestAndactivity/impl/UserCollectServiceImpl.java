package com.yq.ms.service.contestAndactivity.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityInformation;
import com.yq.ms.entity.contestAndactivity.Activity;
import com.yq.ms.entity.contestAndactivity.Contest;
import com.yq.ms.entity.contestAndactivity.EventDynamics;
import com.yq.ms.entity.contestAndactivity.UserCollect;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.permission.User;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.contestAndactivity.ActivityMapper;
import com.yq.ms.mapper.contestAndactivity.ContestMapper;
import com.yq.ms.mapper.contestAndactivity.EventDynamicsMapper;
import com.yq.ms.mapper.contestAndactivity.UserCollectMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.contestAndactivity.ActivityService;
import com.yq.ms.service.contestAndactivity.UserCollectService;
import com.yq.ms.vo.CommodityInformationVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 活动 服务实现类
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@Service
public class UserCollectServiceImpl extends ServiceImpl<UserCollectMapper, UserCollect> implements UserCollectService {
    @Resource
    UserCollectMapper userCollectMapper;
    @Resource
    ActivityMapper activityMapper;
    @Resource
    ContestMapper contestMapper;
    @Resource
    EventDynamicsMapper eventDynamicsMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Override
    public Map activityUserCollect(EventDynamicsModel eventDynamicsModel) {
        //type
        //0-赛事动态 1-赛事成果,2-赛事 3-活动   4-商品    5-教师  6-课程  7-动态
        User user = UserThreadLocal.get();
        Map<Object, Object> map = new HashMap<>();
        if (eventDynamicsModel.getType()==3){
            List<UserCollect> userCollects = userCollectMapper.selectList(new QueryWrapper<UserCollect>()
                    .eq("type", 3).eq("user_id", user.getId()));
            if (userCollects.size()>0){
                ArrayList<Long> longs = new ArrayList<>();
                userCollects.stream().forEach(userCollect -> longs.add(userCollect.getOtherId()));
                List<Activity> activities = activityMapper.selectBatchIds(longs);
                map.put("result",activities);
                return map;
            }

        }else if (eventDynamicsModel.getType()==2){
            List<UserCollect> userCollects = userCollectMapper.selectList(new QueryWrapper<UserCollect>()
                    .eq("type", 2).eq("user_id", user.getId()));
            if (userCollects.size()>0){
                ArrayList<Long> longs = new ArrayList<>();
                userCollects.stream().forEach(userCollect -> longs.add(userCollect.getOtherId()));
                List<Contest> contests = contestMapper.selectBatchIds(longs);
                map.put("result",contests);
                return map;
            }

       } else if (eventDynamicsModel.getType()==1){
            List<UserCollect> userCollects = userCollectMapper.selectList(new QueryWrapper<UserCollect>()
                    .eq("type", 1).eq("user_id", user.getId()));
            if (userCollects.size()>0){
                ArrayList<Long> longs = new ArrayList<>();
                userCollects.stream().forEach(userCollect -> longs.add(userCollect.getOtherId()));
                List<EventDynamics> eventDynamics = eventDynamicsMapper.selectBatchIds(longs);
                map.put("result",eventDynamics);
                return map;
            }

        }else if (eventDynamicsModel.getType()==0){
            List<UserCollect> userCollects = userCollectMapper.selectList(new QueryWrapper<UserCollect>()
                    .eq("type", 0).eq("user_id", user.getId()));
            if (userCollects.size()>0){
                ArrayList<Long> longs = new ArrayList<>();
                userCollects.stream().forEach(userCollect -> longs.add(userCollect.getOtherId()));
                List<EventDynamics> eventDynamics = eventDynamicsMapper.selectBatchIds(longs);
                map.put("result",eventDynamics);
                return map;
            }

        }else if (eventDynamicsModel.getType()==4){
            IPage<CommodityInformation> iPage=new Page<>(1,1000);
            CommodityInformationVo vo=new CommodityInformationVo();
            vo.setPage(1);
            vo.setSize(1000);
            vo.setUserId(UserThreadLocal.get().getId());
            vo.setSplx(eventDynamicsModel.getSplx());
            eventDynamicsMapper.page(iPage,vo);
            List<CommodityInformation> records = iPage.getRecords();
            map.put("result",records);
            return map;
        }else if (eventDynamicsModel.getType()==5){
            Long userId = UserThreadLocal.get().getId();
            List<TeacherInformation> cxsslb = teacherInformationMapper.cxsslb(userId);
            map.put("result",cxsslb);
            return map;
        }else if (eventDynamicsModel.getType()==6){
            Long userId = UserThreadLocal.get().getId();
            List<JwCourse> cxsclb = jwCourseMapper.cxsclb(userId);
            map.put("result",cxsclb);
            return map;
        }

        return map;
    }

    @Override
    public Integer cxsfsc(UserCollect userCollect) {
        Long id = UserThreadLocal.get().getId();
        QueryWrapper<UserCollect> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("other_id",userCollect.getOtherId());
        queryWrapper.eq("user_id",id);
        boolean equals = userCollectMapper.exists(queryWrapper);
        if (equals){
           return 1;
        }
        return 0;
    }

    @Override
    public Long cxssl(UserCollect userCollect) {
        Long id = UserThreadLocal.get().getId();
        QueryWrapper<UserCollect> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("other_id",userCollect.getOtherId());
        queryWrapper.eq("user_id",id);
        Long aLong = userCollectMapper.selectCount(queryWrapper);

        return aLong;
    }
}
