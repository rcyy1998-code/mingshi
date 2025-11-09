package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.KcjhDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.JwSemesterCourseMapper;
import com.yq.ms.service.jw.JwSemesterCourseService;
import com.yq.ms.utils.DateTimeUtil;
import com.yq.ms.vo.JwSemesterCourseVo;
import com.yq.ms.vo.KcjhVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * <p>
 * 教务-学期-课程 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
@Transactional
public class JwSemesterCourseServiceImpl extends ServiceImpl<JwSemesterCourseMapper, JwSemesterCourse> implements JwSemesterCourseService {

    @Resource
    JwSemesterCourseMapper jwSemesterCourseMapper;


    @Override
    public IPage<KcjhDto> kcjh(KcjhVo vo) {
        vo.setTeacherId(UserThreadLocal.get().getTeacherId());
        IPage<KcjhDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseMapper.kcjh(iPage,vo);
        return iPage;
    }

    @Override
    public IPage<JwCourse> cxsykc(JwSemesterCourseVo vo) {
        IPage<JwCourse> iPage=new Page<>(vo.getPage(),vo.getSize());
        vo.setD(DateTimeUtil.getStrDateTime3(new Date()));
        vo.setState(1);
        jwSemesterCourseMapper.cxsykc(iPage,vo);
        return iPage;
    }
}
