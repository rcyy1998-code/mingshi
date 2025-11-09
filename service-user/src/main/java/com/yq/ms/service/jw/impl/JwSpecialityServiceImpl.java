package com.yq.ms.service.jw.impl;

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
    public IPage<JwSpeciality> page(PageVo pageVo) {
        IPage<JwSpeciality> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        jwSpecialityMapper.page(iPage,pageVo);
        return iPage;
    }
}
