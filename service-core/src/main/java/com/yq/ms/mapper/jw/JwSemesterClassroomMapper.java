package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.jw.JwSemesterClassroom;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 教务-学期信息-关联教室 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterClassroomMapper extends BaseMapper<JwSemesterClassroom> {

    @Select("SELECT * FROM t_jw_semester_classroom WHERE is_delete=0 AND semester_id=#{v.semesterId} AND organization_id=#{v.organizationId}")
    List<JwSemesterClassroom> all(@Param("v") JwSemesterClassroom jwSemesterClassroom);


    @Delete("DELETE FROM t_jw_semester_classroom WHERE semester_id=#{semesterId} AND organization_id=#{organizationId}")
    Long deletexx(@Param("semesterId") Long semesterId,@Param("organizationId") Long organizationId);
}
