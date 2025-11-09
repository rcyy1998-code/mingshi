package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.PageVo;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public void add(TeacherTeamMember teacherTeamMember) {
        QueryWrapper<TeacherTeamMember> queryWrapper=new QueryWrapper<>();
        queryWrapper.in("audit_state",0,1);
        queryWrapper.eq("jw_speciality_dl_id",teacherTeamMember.getJwSpecialityDlId());
        queryWrapper.eq("jw_speciality_zy_id",teacherTeamMember.getJwSpecialityZyId());
        boolean exists = teacherTeamMemberMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("请不要重复申请");
        }

        teacherTeamMember.setJsId(UserThreadLocal.get().getTeacherId());
        teacherTeamMember.setAuditState(0);
        teacherTeamMember.setMsAuditState(0);
        teacherTeamMember.setPtAuditState(0);
        teacherTeamMemberMapper.insert(teacherTeamMember);
    }

    @Override
    public void auditMs(TeacherTeamMember teacherTeamMember) {
        TeacherTeamMember member = teacherTeamMemberMapper.selectById(teacherTeamMember.getId());
        member.setMsAuditState(teacherTeamMember.getMsAuditState());
        member.setMsAuditTime(new Date());
        member.setMsAuditExplain(teacherTeamMember.getMsAuditExplain());
        member.setMsAuditUserId(UserThreadLocal.get().getId());
        if (member.getMsAuditState()==1){

        }else {
            member.setAuditState(2);
        }
        teacherTeamMemberMapper.updateById(member);
    }

    @Override
    public IPage<TeacherInformation> shlb1(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        teacherInformationMapper.shlb1(iPage,vo);
        return iPage;
    }
    @Override
    public IPage<TeacherInformation> shlb2(TeacherInformationVo vo) {
        IPage<TeacherInformation> iPage=new Page<>(vo.getPage(),vo.getSize());
        teacherInformationMapper.shlb2(iPage,vo);
        return iPage;
    }

    @Override
    public void jsjc(TeacherTeamMember teacherTeamMember) {
        TeacherTeamMember member = teacherTeamMemberMapper.selectById(teacherTeamMember.getId());
        member.setSqjc(3);
        member.setSqsj(new Date());
        member.setPtJcAuditState(0);
        teacherTeamMemberMapper.updateById(member);
    }

    @Override
    public void msjc(TeacherTeamMember teacherTeamMember) {
        TeacherTeamMember member = teacherTeamMemberMapper.selectById(teacherTeamMember.getId());
        member.setSqjc(2);
        member.setSqsj(new Date());
        member.setPtJcAuditState(0);
        teacherTeamMemberMapper.updateById(member);
    }

    @Override
    public TeacherTeamMember cxsqxq(Long id) {
        TeacherTeamMember member = teacherTeamMemberMapper.byId(id);
        TeacherInformation js = teacherInformationMapper.selectById(member.getJsId());
        TeacherInformation ms = teacherInformationMapper.selectById(member.getMsId());
        member.setJs(js);
        member.setMs(ms);
        return member;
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
