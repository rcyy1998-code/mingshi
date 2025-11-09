package com.yq.ms.mapper.jw;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseXgsDto;
import com.yq.ms.dto.XgsKcDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseXgs;
import com.yq.ms.vo.JwSemesterCourseXgsVo;
import com.yq.ms.vo.XgsKcVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学管师 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-19
 */
public interface JwSemesterCourseXgsMapper extends BaseMapper<JwSemesterCourseXgs> {

    List<JwSemesterCourseXgsDto> kfp(@Param("v") JwSemesterCourseXgsVo vo);

    @Delete(("DELETE FROM t_jw_semester_course_xgs WHERE teacher_id=#{teacherId}"))
    Long deleteAll(@Param("teacherId") Long teacherId);


    List<JwCourse> yfp(@Param("v") JwSemesterCourseXgsVo vo);


    IPage<XgsKcDto> kclb(IPage<XgsKcDto> iPage,@Param("v") XgsKcVo xgsKcVo);
}
