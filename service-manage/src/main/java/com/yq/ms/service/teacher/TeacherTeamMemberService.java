package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherTeamMember;
import com.yq.ms.vo.TeacherInformationVo;

import java.util.List;

/**
 * <p>
 * 老师-团队成员 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherTeamMemberService extends IService<TeacherTeamMember> {

    /**
     * 审核
     * */
    void audit(TeacherTeamMember teacherTeamMember);
    /**
     * 审核列表（教师）
     * */
    IPage<TeacherInformation> shlb(TeacherInformationVo vo);

    /**
     * 解除关联审核
     * */
    void jcsh(TeacherTeamMember teacherTeamMember);
    /**
     * 平台解除关联
     * */
    void ptjc(TeacherTeamMember teacherTeamMember);
    /**
     * 解除列表（教师）
     * */
    IPage<TeacherInformation> ptjclb1(TeacherInformationVo vo);
    /**
     * 解除列表（名师）
     * */
    IPage<TeacherInformation> ptjclb2(TeacherInformationVo vo);

    List<TeacherInformation> list1(TeacherInformationVo teacherInformationVo);
    List<TeacherInformation> list2(TeacherInformationVo teacherInformationVo);
}
