package com.yq.ms.mapper.teacher;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.teacher.TeacherTeamMember;

/**
 * <p>
 * 老师-团队成员 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherTeamMemberMapper extends BaseMapper<TeacherTeamMember> {

    TeacherTeamMember byId(Long id);
}
