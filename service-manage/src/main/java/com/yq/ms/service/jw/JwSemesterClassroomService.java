package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterClassroom;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterOrganization;

/**
 * <p>
 * 教务-学期信息-关联教室 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterClassroomService extends IService<JwSemesterClassroom> {


    void add(JwSemester jwSemester);
    void delete(JwSemesterClassroom jwSemesterClassroom);

    void updateState(JwSemesterClassroom jwSemesterClassroom);
}
