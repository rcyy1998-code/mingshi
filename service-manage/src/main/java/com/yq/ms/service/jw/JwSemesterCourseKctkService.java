package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.entity.jw.JwSemesterCourseKctk;
import com.yq.ms.vo.JwSemesterCourseKctkVo;

/**
 * <p>
 * 教务-学期-课程-课程退课 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
public interface JwSemesterCourseKctkService extends IService<JwSemesterCourseKctk> {

    void kctk(JwSemesterCourse jwSemesterCourse);
    IPage<JwSemesterCourseKctk> page(JwSemesterCourseKctkVo vo);
}
