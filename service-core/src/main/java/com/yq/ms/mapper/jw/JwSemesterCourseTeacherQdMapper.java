package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yq.ms.dto.JwSemesterCourseTeacherQdDto;
import com.yq.ms.dto.XyqdDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.contestAndactivity.model.KQTeacherToStudent;
import com.yq.ms.entity.jw.JwSemesterCourseTeacherQd;
import com.yq.ms.vo.XyqdVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-学期-课程-教师-签到记录 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseTeacherQdMapper extends BaseMapper<JwSemesterCourseTeacherQd> {
    Page<KQTeacherToStudent> kqjs(@Param("page") Page<KQTeacherToStudent> page, @Param("model") EventDynamicsModel model);

    Page<KQTeacherToStudent> kqxy(@Param("page")Page<KQTeacherToStudent> page,@Param("model") EventDynamicsModel model);

    Page<KQTeacherToStudent> qqjs(@Param("page")Page<KQTeacherToStudent> page,@Param("model") EventDynamicsModel model);

    Page<KQTeacherToStudent> qqxy(@Param("page")Page<KQTeacherToStudent> page,@Param("model") EventDynamicsModel model);


    IPage<JwSemesterCourseTeacherQdDto> page(IPage<JwSemesterCourseTeacherQdDto> iPage,@Param("v") PageVo vo);
    IPage<XyqdDto> pageXy(IPage<XyqdDto> iPage, @Param("v") XyqdVo vo);
}
