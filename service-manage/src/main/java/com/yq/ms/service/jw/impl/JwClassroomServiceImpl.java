package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.commodity.CommodityType;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwClassroom;
import com.yq.ms.entity.jw.JwClassroomWeeklyDay;
import com.yq.ms.mapper.commodity.CommodityTypeMapper;
import com.yq.ms.mapper.jw.JwClassroomMapper;
import com.yq.ms.mapper.jw.JwClassroomWeeklyDayMapper;
import com.yq.ms.service.jw.JwClassroomService;
import com.yq.ms.vo.CommodityTypeVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 教务-教室管理 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Service
@Transactional
public class JwClassroomServiceImpl extends ServiceImpl<JwClassroomMapper, JwClassroom> implements JwClassroomService {

    @Resource
    JwClassroomMapper jwClassroomMapper;
    @Resource
    JwClassroomWeeklyDayMapper jwClassroomWeeklyDayMapper;
    @Override
    public void add(JwClassroom jwClassroom) {
        QueryWrapper<JwClassroom> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",jwClassroom.getOrganizationId());
        queryWrapper.eq("name",jwClassroom.getName());
        boolean exists = jwClassroomMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        jwClassroomMapper.insert(jwClassroom);

        QueryWrapper<JwClassroomWeeklyDay> queryWrapper1=new QueryWrapper<>();
        queryWrapper1.isNull("organization_id");
        queryWrapper1.isNull("classroom_id");
        List<JwClassroomWeeklyDay> jwClassroomWeeklyDays = jwClassroomWeeklyDayMapper.selectList(queryWrapper1);
        if (jwClassroomWeeklyDays.size()==0){
            throw new MyException("写入失败：基础信息未完善");
        }
        for (int i = 0; i < jwClassroomWeeklyDays.size(); i++) {
            JwClassroomWeeklyDay jwClassroomWeeklyDay = jwClassroomWeeklyDays.get(i);
            JwClassroomWeeklyDay day=new JwClassroomWeeklyDay();
            day.setOrganizationId(jwClassroom.getOrganizationId());
            day.setClassroomId(jwClassroom.getId());
            day.setSksjNumber(jwClassroomWeeklyDay.getSksjNumber());
            day.setSksjName(jwClassroomWeeklyDay.getSksjName());
            jwClassroomWeeklyDayMapper.insert(day);
        }
    }

    @Override
    public void delete(JwClassroom jwClassroom) {
        jwClassroomMapper.deleteById(jwClassroom.getId());
    }

    @Override
    public void update(JwClassroom jwClassroom) {
        QueryWrapper<JwClassroom> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",jwClassroom.getOrganizationId());
        queryWrapper.eq("name",jwClassroom.getName());
        queryWrapper.notIn("id",jwClassroom.getId());
        boolean exists = jwClassroomMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        JwClassroom jwClassroom1 = jwClassroomMapper.selectById(jwClassroom.getId());
        if (jwClassroom1!=null){
            jwClassroom1.setName(jwClassroom.getName());
            jwClassroom1.setRemarks(jwClassroom.getRemarks());
            jwClassroom1.setRnrs(jwClassroom.getRnrs());
            jwClassroomMapper.updateById(jwClassroom1);
        }
    }

    @Override
    public IPage<JwClassroom> page(PageVo pageVo) {
        IPage<JwClassroom> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<JwClassroom> queryWrapper=new QueryWrapper<>();
        if (pageVo.getLike()!=null && !pageVo.getLike().equals("")){
            queryWrapper.like("name",pageVo.getLike());
        }
        queryWrapper.eq("organization_id",pageVo.getOrganizationId());
        queryWrapper.orderByDesc("id");
        jwClassroomMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
