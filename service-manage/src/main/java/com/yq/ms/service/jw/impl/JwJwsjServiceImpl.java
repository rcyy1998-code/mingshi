package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.entity.jw.JwJwsj;
import com.yq.ms.mapper.jw.JwFestivalMapper;
import com.yq.ms.mapper.jw.JwJwsjMapper;
import com.yq.ms.service.jw.JwJwsjService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-教委时间 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Service
@Transactional
public class JwJwsjServiceImpl extends ServiceImpl<JwJwsjMapper, JwJwsj> implements JwJwsjService {

    @Resource
    JwJwsjMapper jwJwsjMapper;
    @Override
    public void add(JwJwsj jwJwsj) {
        jwJwsjMapper.insert(jwJwsj);
    }

    @Override
    public void update(JwJwsj jwJwsj) {
        JwJwsj jwsj = jwJwsjMapper.selectById(jwJwsj.getId());
        if (jwsj!=null){
            jwsj.setKssj(jwJwsj.getKssj());
            jwsj.setJssj(jwJwsj.getJssj());
            jwsj.setZt(jwJwsj.getZt());
            jwsj.setRemarks(jwJwsj.getRemarks());
            jwJwsjMapper.updateById(jwsj);
        }
    }

    @Override
    public void updateZt(JwJwsj jwJwsj) {
        JwJwsj jwsj = jwJwsjMapper.selectById(jwJwsj.getId());
        if (jwsj!=null){
            if (jwJwsj.getZt()==1){
                jwJwsjMapper.updateZt();
            }
            jwsj.setZt(jwJwsj.getZt());
            jwJwsjMapper.updateById(jwsj);
        }
    }

    @Override
    public void delete(JwJwsj jwJwsj) {
        jwJwsjMapper.deleteById(jwJwsj.getId());
    }

    @Override
    public IPage<JwJwsj> page(PageVo pageVo) {
        IPage<JwJwsj> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<JwJwsj> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",pageVo.getOrganizationId());
        jwJwsjMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }

    @Override
    public JwJwsj cxqydjwsj(JwJwsj jwJwsj) {
        QueryWrapper<JwJwsj> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("organization_id",jwJwsj.getOrganizationId());
        queryWrapper.eq("zt",1);
        JwJwsj jwsj = jwJwsjMapper.selectOne(queryWrapper);
        return jwsj;
    }
}
