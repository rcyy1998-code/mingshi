package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;

/**
 * <p>
 * 教务-学期-课程-教师-签到记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseTeacherQdService extends IService<JwSemesterCourseTeacherQd> {

    void qd(JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd);
}
