package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.dto.XgsKcDto;
import com.yq.ms.entity.jw.*;
import com.yq.ms.vo.XgsKcVo;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学管师 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-19
 */
public interface JwSemesterCourseXgsService extends IService<JwSemesterCourseXgs> {

    IPage<XgsKcDto> kclb(XgsKcVo xgsKcVo);


    List<QdlbDto> qdxy(JwSemesterCourseUser jwSemesterCourseUser);
    List<QdlbDto> qdlb(JwSemesterCourseUser jwSemesterCourseUser);

    void xydq(JwSemesterCourseUserQd jwSemesterCourseUserQd);
    void jsdq(JwSemesterCourseTeacherQd jwSemesterCourseTeacherQd);

    void ryjd(JwSemesterCourseUser jwSemesterCourseUser);
}
