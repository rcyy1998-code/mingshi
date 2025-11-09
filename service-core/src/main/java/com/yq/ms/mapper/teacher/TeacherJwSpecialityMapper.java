package com.yq.ms.mapper.teacher;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import org.apache.ibatis.annotations.Delete;

/**
 * <p>
 * 老师-大类专业 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherJwSpecialityMapper extends BaseMapper<TeacherJwSpeciality> {

    @Delete("DELETE FROM t_teacher_jw_speciality WHERE teacher_id=#{teacherId}")
    Long sc(Long teacherId);
}
