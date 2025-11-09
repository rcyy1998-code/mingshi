package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JwSemesterCourseTeacherQdDto;
import com.yq.ms.dto.XyqdDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.vo.XyqdVo;

/**
 * <p>
 * 教务-学期-课程-教师-签到记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseTeacherQdService extends IService<JwSemesterCourseTeacherQd> {

    IPage<JwSemesterCourseTeacherQdDto> page(PageVo vo);
    IPage<XyqdDto> pageXy(XyqdVo vo);
}
