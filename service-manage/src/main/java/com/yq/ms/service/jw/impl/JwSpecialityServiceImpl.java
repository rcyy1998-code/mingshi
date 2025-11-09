package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.mapper.jw.JwSpecialityMapper;
import com.yq.ms.service.jw.JwSpecialityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.management.Query;
import java.util.Objects;

/**
 * <p>
 * 教务-大类专业 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class JwSpecialityServiceImpl extends ServiceImpl<JwSpecialityMapper, JwSpeciality> implements JwSpecialityService {

    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Override
    public void add(JwSpeciality jwSpeciality) {
        if (jwSpeciality.getType()==2){
            jwSpeciality.setOrganizationId(null);
        }
        jwSpecialityMapper.insert(jwSpeciality);
    }

    @Override
    public void update(JwSpeciality jwSpeciality) {
        JwSpeciality speciality = jwSpecialityMapper.selectById(jwSpeciality.getId());
        if (speciality!=null){
            speciality.setName(jwSpeciality.getName());
            speciality.setAgeMax(jwSpeciality.getAgeMax());
            speciality.setAgeMin(jwSpeciality.getAgeMin());
            jwSpecialityMapper.updateById(speciality);
        }
    }

    @Override
    public void delete(JwSpeciality jwSpeciality) {
        jwSpecialityMapper.deleteById(jwSpeciality.getId());
    }

    @Override
    public IPage<JwSpeciality> page(PageVo pageVo) {
        JwSpeciality speciality = jwSpecialityMapper.selectById(pageVo.getParentId());
        if (speciality==null || speciality.getType()==1 || speciality.getType()==2){
            pageVo.setOrganizationId(null);
        }


        IPage<JwSpeciality> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        jwSpecialityMapper.page(iPage,pageVo);
        return iPage;
    }

    @Override
    public IPage<JwSpeciality> pages(PageVo vo) {
        Page<JwSpeciality> page = new Page<>(vo.getPage(), vo.getSize());
        QueryWrapper<JwSpeciality> wrapper = new QueryWrapper<>();

        if (!Objects.isNull(vo.getOrganizationId()))
            wrapper.eq("organization_id",vo.getOrganizationId());
        if (!Objects.isNull(vo.getParentId()))
            wrapper.eq("parent_id",vo.getParentId());
        if (!Objects.isNull(vo.getLike())&&!"".equals(vo.getLike()))
            wrapper.like("name",vo.getLike());
        wrapper.eq("type",2);

        page = jwSpecialityMapper.selectPage(page,wrapper);
        for (int i = 0;i<page.getRecords().size();i++){
            JwSpeciality jwSpeciality = jwSpecialityMapper.selectById(page.getRecords().get(i).getParentId());
            page.getRecords().get(i).setDlm(jwSpeciality.getName());
        }
        return page;
    }
}
