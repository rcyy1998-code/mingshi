package com.yq.ms.service.jw;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JwSemesterCourseTimetableDto;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.vo.JwSemesterCourseTimetableVo;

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
    IPage<JwSemesterCourseTimetableDto> xgskclbej(JwSemesterCourseTimetableVo vo);
}
