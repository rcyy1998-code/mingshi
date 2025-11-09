package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemesterCourseKcdg;

/**
 * <p>
 * 教务-学期-课程-课程大纲 服务类
 * </p>
 *
 * @author zh
 * @since 2024-09-05
 */
public interface JwSemesterCourseKcdgService extends IService<JwSemesterCourseKcdg> {

    JwSemesterCourseKcdg get(JwSemesterCourseKcdg jwSemesterCourseKcdg);
    void update(JwSemesterCourseKcdg jwSemesterCourseKcdg);
}
