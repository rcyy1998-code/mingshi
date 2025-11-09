package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.dto.JwSemesterCourseTeacherQdDto;
import com.yq.ms.dto.XyqdDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.mapper.jw.JwSemesterCourseTeacherQdMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseTimetableMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.service.jw.JwSemesterCourseTeacherQdService;
import com.yq.ms.vo.XyqdVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 教务-学期-课程-教师-签到记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
@Service
@Transactional
public class JwSemesterCourseTeacherQdServiceImpl extends ServiceImpl<JwSemesterCourseTeacherQdMapper, JwSemesterCourseTeacherQd> implements JwSemesterCourseTeacherQdService {

    @Resource
    JwSemesterCourseTeacherQdMapper jwSemesterCourseTeacherQdMapper;
    @Override
    public IPage<JwSemesterCourseTeacherQdDto> page(PageVo vo) {
        IPage<JwSemesterCourseTeacherQdDto> iPage=new Page<>(vo.getPage(), vo.getSize());
        jwSemesterCourseTeacherQdMapper.page(iPage,vo);

        return iPage;
    }

    @Override
    public IPage<XyqdDto> pageXy(XyqdVo vo) {
        IPage<XyqdDto> iPage=new Page<>(vo.getPage(), vo.getSize());
        jwSemesterCourseTeacherQdMapper.pageXy(iPage,vo);
        return iPage;
    }
}
