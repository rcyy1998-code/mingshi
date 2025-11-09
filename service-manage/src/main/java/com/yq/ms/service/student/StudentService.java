package com.yq.ms.service.student;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.student.Student;
import com.yq.ms.vo.StudentVo;

import java.util.List;

/**
 * <p>
 * 学生表 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface StudentService extends IService<Student> {

    void add(Student student);
    void delete(Student student);
    void update(Student student);
    IPage<Student> page(StudentVo vo);

    Student get(Long id);

    List<Student> byUserMobile(String mobile);
}
