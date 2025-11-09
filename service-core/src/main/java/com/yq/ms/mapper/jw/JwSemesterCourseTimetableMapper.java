package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.dto.QdxxDto;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;
import com.yq.ms.vo.QdxxVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-课程-时间表 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface JwSemesterCourseTimetableMapper extends BaseMapper<JwSemesterCourseTimetable> {


    @Update("UPDATE t_jw_semester_course_timetable SET course_id=NULL ,teacher_id=NULL WHERE id=#{id}")
    Long qk(Long id);


    Long cxsfch(@Param("v") JwSemesterCourseTimetable jwSemesterCourseTimetable);
    List<JwSemesterCourseTimetable> all(@Param("j") JwSemesterCourseTimetable jwSemesterCourseTimetable);

    List<TeacherInformation> cxkcjs(@Param("semesterId") Long semesterId,@Param("organizationId") Long organizationId,@Param("courseId") Long courseId);


    IPage<JwSemesterCourseTimetableDto> jskclb(IPage<JwSemesterCourseTimetableDto> iPage,@Param("v") JwSemesterCourseTimetableVo vo);
    IPage<JwSemesterCourseTimetableDto> jskclbej(IPage<JwSemesterCourseTimetableDto> iPage,@Param("v") JwSemesterCourseTimetableVo vo);
    IPage<JwSemesterCourseTimetableDto> xgskclbej(IPage<JwSemesterCourseTimetableDto> iPage,@Param("v") JwSemesterCourseTimetableVo vo);


    IPage<QdxxDto> htqdxx(IPage<QdxxDto> iPage,@Param("v")QdxxVo vo);
    @Delete("DELETE FROM t_jw_semester_course_timetable WHERE semester_id=#{id}")
    Long scBySemesterId(Long id);

    List<JwSemesterCourseTimetable> cxqdqk(@Param("teacherId") Long teaherId,@Param("rq") String rq);


    List<Map<String,Object>> kqjl(@Param("teacherId") Long teaherId,@Param("rq") String rq);
}
