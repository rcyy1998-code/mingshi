package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseBkStudent;
import com.yq.ms.mapper.jw.JwSemesterCourseBkStudentMapper;
import com.yq.ms.service.jw.JwSemesterCourseBkStudentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-补课课程-学员 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
@Service
@Transactional
public class JwSemesterCourseBkStudentServiceImpl extends ServiceImpl<JwSemesterCourseBkStudentMapper, JwSemesterCourseBkStudent> implements JwSemesterCourseBkStudentService {

    @Resource
    JwSemesterCourseBkStudentMapper jwSemesterCourseBkStudentMapper;
    @Override
    public IPage<JwSemesterCourseBkStudent> page(PageVo vo) {
        IPage<JwSemesterCourseBkStudent> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseBkStudentMapper.page(iPage,vo);
        return iPage;
    }

    @Override
    public void add(JwSemesterCourseBkStudent jwSemesterCourseBkStudent) {
        QueryWrapper<JwSemesterCourseBkStudent> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("bk_id",jwSemesterCourseBkStudent.getBkId());
        queryWrapper.eq("student_id",jwSemesterCourseBkStudent.getStudentId());
        boolean exists = jwSemesterCourseBkStudentMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("请不要重复报名");
        }

        jwSemesterCourseBkStudent.setType(2);
        jwSemesterCourseBkStudentMapper.insert(jwSemesterCourseBkStudent);
    }
}
