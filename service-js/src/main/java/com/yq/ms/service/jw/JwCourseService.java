package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;

/**
 * <p>
 * 教务-课程信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
public interface JwCourseService extends IService<JwCourse> {


    JwCourse get(Long id);
    JwCourse byTimetableId(Long id);
    JwCourse byJsctId(Long id);

}
