package com.yq.ms.mapper.student;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.student.Student;
import com.yq.ms.vo.StudentVo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 学生表 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface StudentMapper extends BaseMapper<Student> {
    IPage<Student> page(IPage<Student> iPage,@Param("v") PageVo vo);
    IPage<Student> pageHt(IPage<Student> iPage,@Param("v") StudentVo vo);


    @Select("SELECT s.* FROM t_student_extend se LEFT JOIN t_student s ON s.id=se.student_id WHERE se.is_delete=0  AND se.parent_id=#{userId}")
    List<Student> byUserId(Long userId);
}
