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
    public void audit(TeacherTeamMember teacherTeamMember) {
        TeacherTeamMember member = teacherTeamMemberMapper.selectById(teacherTeamMember.getId());
        member.setPtAuditState(teacherTeamMember.getPtAuditState());
        member.setPtAuditTime(new Date());
        member.setPtAuditExplain(teacherTeamMember.getPtAuditExplain());
        member.setPtAuditUserId(UserThreadLocal.get().getId());
        if (member.getPtAuditState()==1){
            member.setAuditState(1);
        }else {
            member.setAuditState(2);
        }
        teacherTeamMemberMapper.updateById(member);
    }

    @Override
    public IPage<TeacherInformation> shlb(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        teacherInformationMapper.shlb(iPage,vo);
        return iPage;
    }

    @Override
    public void jcsh(TeacherTeamMember teacherTeamMember) {
        TeacherTeamMember member = teacherTeamMemberMapper.selectById(teacherTeamMember.getId());
        member.setPtJcAuditState(teacherTeamMember.getPtJcAuditState());
        member.setPtJcAuditUserId(UserThreadLocal.get().getId());
        member.setPtJcAuditTime(new Date());
        member.setPtJcAuditExplain(teacherTeamMember.getPtJcAuditExplain());
        if (teacherTeamMember.getPtJcAuditState()==1){
            member.setAuditState(3);
        }
        teacherTeamMemberMapper.updateById(member);
    }

    @Override
    public void ptjc(TeacherTeamMember teacherTeamMember) {
        TeacherTeamMember member = teacherTeamMemberMapper.selectById(teacherTeamMember.getId());
        member.setAuditState(0);
        member.setSqjc(1);
        member.setPtJcAuditState(0);
        member.setPtJcAuditUserId(null);
        member.setPtJcAuditTime(null);
        teacherTeamMemberMapper.updateById(member);
    }

    @Override
    public IPage<TeacherInformation> ptjclb1(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        teacherInformationMapper.ptjclb1(iPage,vo);
        return iPage;
    }

    @Override
    public IPage<TeacherInformation> ptjclb2(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        teacherInformationMapper.ptjclb2(iPage,vo);
        return iPage;
    }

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
