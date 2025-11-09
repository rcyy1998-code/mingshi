package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JskcDto;
import com.yq.ms.entity.jw.JwClassroomWeeklyDay;
import com.yq.ms.entity.jw.JwSemesterClassroomCourse;
import com.yq.ms.vo.JwSemesterClassroomCourseVo;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * <p>
 * 教务-学期信息-教室-课程 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-25
 */
public interface JwSemesterClassroomCourseService extends IService<JwSemesterClassroomCourse> {
    void add(JwSemesterClassroomCourse jwSemesterClassroomCourse);
    void xgsj(JwSemesterClassroomCourse jwSemesterClassroomCourse);
    void qk(JwSemesterClassroomCourse jwSemesterClassroomCourse);
    void update(JwSemesterClassroomCourse jwSemesterClassroomCourse);
    void delete(JwSemesterClassroomCourse jwSemesterClassroomCourse);
    List<List<JwSemesterClassroomCourse>> all(JwSemesterClassroomCourse jwSemesterClassroomCourse);

    void addAll(JwSemesterClassroomCourseVo vo);

    IPage<JskcDto>  jskc(JwSemesterClassroomCourseVo vo);
    IPage<JskcDto>  xgskc(JwSemesterClassroomCourseVo vo);
}
