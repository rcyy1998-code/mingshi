package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.KcjhDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.vo.JwSemesterCourseVo;
import com.yq.ms.vo.KcjhVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface JwSemesterCourseMapper extends BaseMapper<JwSemesterCourse> {

    List<JwSemesterCourse> cckc(@Param("v") JwSemesterCourse jwSemesterCourse);
    @Select("SELECT o.id,o.`name` FROM t_jw_semester_course sc LEFT JOIN t_organization o ON o.id=sc.organization_id WHERE sc.is_delete=0 AND sc.semester_id=#{v.semesterId} AND sc.cckc>0 GROUP BY sc.organization_id ")
    List<Organization> all(@Param("v") JwSemesterCourse jwSemesterCourse);


    IPage<JwCourse> cxsykc(IPage<JwCourse> iPage,@Param("v") JwSemesterCourseVo vo);


    IPage<KcjhDto> kcjh(IPage<KcjhDto> iPage,@Param("v") KcjhVo vo);
    @Delete("DELETE FROM t_jw_semester_course WHERE semester_id=#{id}")
    Long scBySemesterId(Long id);
}
