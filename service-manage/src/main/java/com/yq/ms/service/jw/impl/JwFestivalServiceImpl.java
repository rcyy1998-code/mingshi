package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.JwFestival;
import com.yq.ms.mapper.jw.JwFestivalMapper;
import com.yq.ms.service.jw.JwFestivalService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwFestivalVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-节假日 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-22
 */
@Service
@Transactional
public class JwFestivalServiceImpl extends ServiceImpl<JwFestivalMapper, JwFestival> implements JwFestivalService {

    @Resource
    JwFestivalMapper jwFestivalMapper;
    @Override
    public void add(JwFestival jwFestival) {
        QueryWrapper<JwFestival> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("rq",jwFestival.getRq());
        queryWrapper.eq("year",jwFestival.getYear());
        boolean exists = jwFestivalMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("日期重复");
        }
        Integer zhouji = DateTimeUtil.zhouji(jwFestival.getRq());
        switch (zhouji){
            case 0:jwFestival.setZj("周天");
            break;
            case 1:jwFestival.setZj("周一");
                break;
            case 2:jwFestival.setZj("周二");
                break;
            case 3:jwFestival.setZj("周三");
                break;
            case 4:jwFestival.setZj("周四");
                break;
            case 5:jwFestival.setZj("周五");
                break;
            case 6:jwFestival.setZj("周刘");
                break;
        }

        jwFestivalMapper.insert(jwFestival);
    }

    @Override
    public void update(JwFestival jwFestival) {
        QueryWrapper<JwFestival> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("rq",jwFestival.getRq());
        queryWrapper.eq("year",jwFestival.getYear());
        queryWrapper.notIn("id",jwFestival.getId());
        boolean exists = jwFestivalMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("日期重复");
        }

        JwFestival festival = jwFestivalMapper.selectById(jwFestival.getId());
        if (festival!=null){
            festival.setRq(jwFestival.getRq());
            Integer zhouji = DateTimeUtil.zhouji(jwFestival.getRq());
            switch (zhouji){
                case 0:festival.setZj("周天");
                    break;
                case 1:festival.setZj("周一");
                    break;
                case 2:festival.setZj("周二");
                    break;
                case 3:festival.setZj("周三");
                    break;
                case 4:festival.setZj("周四");
                    break;
                case 5:festival.setZj("周五");
                    break;
                case 6:festival.setZj("周六");
                    break;
            }
            festival.setJrmc(festival.getJrmc());
            jwFestivalMapper.updateById(festival);
        }
    }

    @Override
    public void delete(JwFestival jwFestival) {
        jwFestivalMapper.deleteById(jwFestival.getId());
    }

    @Override
    public IPage<JwFestival> page(JwFestivalVo pageVo) {
        IPage<JwFestival> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        QueryWrapper<JwFestival> queryWrapper=new QueryWrapper<>();
        if (pageVo.getYear()!=null){
            queryWrapper.eq("year",pageVo.getYear());
        }
        jwFestivalMapper.selectPage(iPage,queryWrapper);
        return iPage;
    }
}
