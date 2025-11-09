package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherTeamMember;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.mapper.teacher.TeacherTeamMemberMapper;
import com.yq.ms.service.teacher.TeacherTeamMemberService;
import com.yq.ms.vo.TeacherInformationVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 老师-团队成员 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherTeamMemberServiceImpl extends ServiceImpl<TeacherTeamMemberMapper, TeacherTeamMember> implements TeacherTeamMemberService {

    @Resource
    TeacherTeamMemberMapper teacherTeamMemberMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;


    @Override
    public List<TeacherInformation> list1(TeacherInformationVo teacherInformationVo) {
        List<TeacherInformation> teacherInformations = teacherInformationMapper.list1(teacherInformationVo);
        return teacherInformations;
    }

    @Override
    public List<TeacherInformation> list2(TeacherInformationVo teacherInformationVo) {
        List<TeacherInformation> teacherInformations = teacherInformationMapper.list2(teacherInformationVo);
        return teacherInformations;
    }
}
