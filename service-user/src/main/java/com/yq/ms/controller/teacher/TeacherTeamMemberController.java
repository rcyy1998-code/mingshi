package com.yq.ms.controller.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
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

