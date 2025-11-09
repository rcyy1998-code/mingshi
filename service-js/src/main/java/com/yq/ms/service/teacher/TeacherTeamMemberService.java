package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherTeamMember;
import com.yq.ms.vo.TeacherInformationVo;

import java.util.List;
import java.util.Map;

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
     * 教师申请
     * */
    void add(TeacherTeamMember teacherTeamMember);
    /**
     * 名师审核
     * */
    void auditMs(TeacherTeamMember teacherTeamMember);
    /**
     * 审核列表（教师）
     * */
    IPage<TeacherInformation> shlb1(TeacherInformationVo vo);
    /**
     * 审核列表（名师）
     * */
    IPage<TeacherInformation> shlb2(TeacherInformationVo vo);


    /**
     * 教师解除关联
     * */
    void jsjc(TeacherTeamMember teacherTeamMember);
    /**
     * 名师解除关联
     * */
    void msjc(TeacherTeamMember teacherTeamMember);

    TeacherTeamMember cxsqxq(Long id);


    List<TeacherInformation> list1(TeacherInformationVo teacherInformationVo);
    List<TeacherInformation> list2(TeacherInformationVo teacherInformationVo);
}
