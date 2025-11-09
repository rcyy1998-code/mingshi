package com.yq.ms.controller.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherTeamMember;
import com.yq.ms.service.teacher.TeacherTeamMemberService;
import com.yq.ms.vo.TeacherInformationVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 老师-团队成员 前端控制器
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/teacher-team-member")
public class TeacherTeamMemberController {

    @Resource
    TeacherTeamMemberService teacherTeamMemberService;

    @PostMapping("add")
    public ApiResult add(@RequestBody TeacherTeamMember teacherTeamMember){
        teacherTeamMemberService.add(teacherTeamMember);
        return  ApiResult.ok();
    }

    @PostMapping("auditMs")
    public ApiResult auditMs(@RequestBody TeacherTeamMember teacherTeamMember){
        teacherTeamMemberService.auditMs(teacherTeamMember);
        return  ApiResult.ok();
    }
    @PostMapping("jsjc")
    public ApiResult jsjc(@RequestBody TeacherTeamMember teacherTeamMember){
        teacherTeamMemberService.jsjc(teacherTeamMember);
        return  ApiResult.ok();
    }
    @PostMapping("msjc")
    public ApiResult msjc(@RequestBody TeacherTeamMember teacherTeamMember){
        teacherTeamMemberService.msjc(teacherTeamMember);
        return  ApiResult.ok();
    }
    @PostMapping("shlb1")
    public ApiResult shlb1(@RequestBody TeacherInformationVo teacherInformationVo){
        teacherInformationVo.setId(UserThreadLocal.get().getTeacherId());
        IPage<TeacherInformation> iPage = teacherTeamMemberService.shlb1(teacherInformationVo);
        return  ApiResult.ok().data(iPage);
    }
    @PostMapping("shlb2")
    public ApiResult shlb2(@RequestBody TeacherInformationVo teacherInformationVo){
        teacherInformationVo.setId(UserThreadLocal.get().getTeacherId());
        IPage<TeacherInformation> iPage = teacherTeamMemberService.shlb2(teacherInformationVo);
        return  ApiResult.ok().data(iPage);
    }

    @PostMapping("cxsqxq")
    public ApiResult cxsqxq(@RequestBody TeacherInformationVo teacherInformationVo){
        TeacherTeamMember cxsqxq = teacherTeamMemberService.cxsqxq(teacherInformationVo.getId());
        return  ApiResult.ok().data(cxsqxq);
    }

    @PostMapping("list1")
    public ApiResult list1(@RequestBody TeacherInformationVo vo){
        if (vo.getAuditState()==null){
            vo.setAuditState(1);
        }

        List<TeacherInformation> teacherInformations = teacherTeamMemberService.list1(vo);
        return  ApiResult.ok().data(teacherInformations);
    }

    @PostMapping("list2")
    public ApiResult list2(@RequestBody TeacherInformationVo vo){
        if (vo.getAuditState()==null){
            vo.setAuditState(1);
        }
        List<TeacherInformation> teacherInformations = teacherTeamMemberService.list2(vo);
        return  ApiResult.ok().data(teacherInformations);
    }
}

