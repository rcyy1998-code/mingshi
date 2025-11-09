package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JskcDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.vo.JwSemesterClassroomCourseVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <p>
 * 教务-学期信息-教室-课程 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterClassroomCourseMapper extends BaseMapper<JwSemesterClassroomCourse> {

    List<JwSemesterClassroomCourse> all(@Param("j") JwSemesterClassroomCourse jwSemesterClassroomCourse);


    @Update("UPDATE t_jw_semester_classroom_course SET course_id=NULL ,teacher_id=NULL WHERE id=#{id}")
    Long qk(Long id);

    Long cxsfch(@Param("v") JwSemesterClassroomCourse jwSemesterClassroomCourse);

    List<JwCourse> cxkc(@Param("v") JwSemesterClassroomCourse jwSemesterClassroomCourse);

    @Update("UPDATE t_jw_semester_classroom_course SET course_id=NULL,teacher_id=NULL WHERE id=#{id}")
    Long zwk(Long id);

    @Delete("DELETE FROM t_jw_semester_classroom_course WHERE id=#{id}")
    Long scById(Long id);


    @Delete("DELETE FROM t_jw_semester_classroom_course WHERE semester_id=#{semesterId} AND organization_id=#{organizationId} AND classroom_id=#{classroomId} AND sksj_number=#{sksjNumber}")
    Long sc(@Param("semesterId") Long semesterId,@Param("organizationId") Long organizationId,@Param("classroomId") Long classroomId,@Param("sksjNumber") Integer sksjNumber);



    IPage<JskcDto> jskc(IPage<JskcDto> iPage,@Param("v")JwSemesterClassroomCourseVo vo);
    IPage<JskcDto> xgskc(IPage<JskcDto> iPage,@Param("v")JwSemesterClassroomCourseVo vo);
}
