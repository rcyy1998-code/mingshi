package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;
import com.yq.ms.entity.jw.JwSemesterCourseUserQj;

/**
 * <p>
 * 教务-学期-课程-用户-请假记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseUserQjService extends IService<JwSemesterCourseUserQj> {

    void qj(JwSemesterCourseUserQj jwSemesterCourseUserQj);
}
