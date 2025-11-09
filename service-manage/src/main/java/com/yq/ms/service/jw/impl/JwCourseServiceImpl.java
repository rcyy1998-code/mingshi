package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.service.jw.JwCourseService;
import com.yq.ms.vo.JwCourseVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.management.Query;

/**
 * <p>
 * 教务-课程信息 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
@Service
@Transactional
public class JwCourseServiceImpl extends ServiceImpl<JwCourseMapper, JwCourse> implements JwCourseService {

    @Resource
    JwCourseMapper jwCourseMapper;
    @Override
    public void add(JwCourse jwCourse) {
        QueryWrapper<JwCourse> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("name",jwCourse.getName());
        boolean exists = jwCourseMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }
        jwCourseMapper.insert(jwCourse);
    }

    @Override
    public void update(JwCourse jwCourse) {
        QueryWrapper<JwCourse> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("name",jwCourse.getName());
        queryWrapper.notIn("id",jwCourse.getId());
        boolean exists = jwCourseMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("名称重复");
        }

        JwCourse course = jwCourseMapper.selectById(jwCourse.getId());
        jwCourse.setCreateTime(course.getCreateTime());
        jwCourseMapper.updateById(jwCourse);
    }

    @Override
    public void delete(JwCourse jwCourse) {
        jwCourseMapper.deleteById(jwCourse.getId());
    }

    @Override
    public IPage<JwCourse> page(JwCourseVo vo) {
        IPage<JwCourse> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwCourseMapper.page(iPage,vo);
        return iPage;
    }

    @Override
    public JwCourse get(Long id) {
        JwCourse course = jwCourseMapper.get(id);
        return course;
    }
}
