package com.yq.ms.mapper.teacher;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 老师-大类专业-班型 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherJwSpecialityBxMapper extends BaseMapper<TeacherJwSpecialityBx> {


    List<TeacherJwSpecialityBx> all(@Param("v") TeacherJwSpecialityBx teacherJwSpecialitybx);

    List<TeacherInformation> gjbxcxjs(@Param("v") JwCourse jwCourse);
    List<TeacherInformation> gjbxcxjs1(@Param("v") JwCourse jwCourse);
    @Delete("DELETE FROM t_teacher_jw_speciality_bx WHERE teacher_id=#{teacherId}")
    Long sc(Long teacherId);
}
