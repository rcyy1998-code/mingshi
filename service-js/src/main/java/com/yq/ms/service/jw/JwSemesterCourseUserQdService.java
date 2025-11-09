package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemesterCourseUserQd;

/**
 * <p>
 * 教务-学期-课程-用户-签到记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseUserQdService extends IService<JwSemesterCourseUserQd> {

    void qd(JwSemesterCourseUserQd jwSemesterCourseUserQd);
    void ryjd(JwSemesterCourseUserQd jwSemesterCourseUserQd);
}
