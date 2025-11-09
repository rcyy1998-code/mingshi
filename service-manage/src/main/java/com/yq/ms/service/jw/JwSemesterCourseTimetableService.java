package com.yq.ms.service.jw;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.QdxxDto;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.vo.QdxxVo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-课程-时间表 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface JwSemesterCourseTimetableService extends IService<JwSemesterCourseTimetable> {

    void add(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    void qk(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    void update(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    void delete(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    List<Object> all(JwSemesterCourseTimetable jwSemesterCourseTimetable);

    List<JwCourse> courseTeacher(EventDynamicsModel eventDynamicsModel);

    IPage<QdxxDto> htqdxx(QdxxVo vo);

    List<Map<String,Object>> zkb(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    List<Object> kckb(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    List<Object> jskb(JwSemesterCourseTimetable jwSemesterCourseTimetable);
    List<Object> rqkb(JwSemesterCourseTimetable jwSemesterCourseTimetable);
}
