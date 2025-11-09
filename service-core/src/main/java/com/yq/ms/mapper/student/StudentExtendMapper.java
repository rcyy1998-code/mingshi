package com.yq.ms.mapper.student;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.ms.entity.student.StudentExtend;

import java.util.List;

/**
 * <p>
 * 学生-关联家长表 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface StudentExtendMapper extends BaseMapper<StudentExtend> {

    List<StudentExtend> all(Long studentId);
}
