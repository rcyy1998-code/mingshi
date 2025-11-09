package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.jw.JwSemesterOrganization;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-学期信息-关联机构 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterOrganizationMapper extends BaseMapper<JwSemesterOrganization> {

    @Delete("DELETE FROM t_jw_semester_organization WHERE semester_id=#{semesterId} AND organization_id=#{organizationId}")
    Long deletexx(@Param("semesterId") Long semesterId,@Param("organizationId") Long organizationId);
}
