package com.yq.ms.service.jw;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;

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

    IPage<JwSemesterCourseTimetableDto> jskclb(JwSemesterCourseTimetableVo vo);
    IPage<JwSemesterCourseTimetableDto> jskclbej(JwSemesterCourseTimetableVo vo);

    List<Map<String,Object>> cxjskc(JwSemesterCourseTimetableVo vo);

    List<Map<String,Object>> kqjl(JwSemesterCourseTimetableVo vo);

}
