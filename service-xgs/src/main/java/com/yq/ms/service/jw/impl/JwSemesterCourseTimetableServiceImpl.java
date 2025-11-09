package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.mapper.jw.JwSemesterCourseTimetableMapper;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-课程-时间表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
@Transactional
public class JwSemesterCourseTimetableServiceImpl extends ServiceImpl<JwSemesterCourseTimetableMapper, JwSemesterCourseTimetable> implements JwSemesterCourseTimetableService {

    @Resource
    JwSemesterCourseTimetableMapper jwSemesterCourseTimetableMapper;

    @Override
    public IPage<JwSemesterCourseTimetableDto> jskclb(JwSemesterCourseTimetableVo vo) {
        vo.setTeacherId(UserThreadLocal.get().getTeacherId());
        IPage<JwSemesterCourseTimetableDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseTimetableMapper.jskclb(iPage,vo);
        return iPage;
    }
    @Override
    public IPage<JwSemesterCourseTimetableDto> xgskclbej(JwSemesterCourseTimetableVo vo) {
        vo.setTeacherId(UserThreadLocal.get().getTeacherId());
        IPage<JwSemesterCourseTimetableDto> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseTimetableMapper.xgskclbej(iPage,vo);
        return iPage;
    }
}
