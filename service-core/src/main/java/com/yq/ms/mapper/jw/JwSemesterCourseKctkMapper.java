package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.jw.JwSemesterCourseKctk;
import com.yq.ms.vo.JwSemesterCourseKctkVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-学期-课程-课程退课 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
public interface JwSemesterCourseKctkMapper extends BaseMapper<JwSemesterCourseKctk> {

    IPage<JwSemesterCourseKctk> page(IPage<JwSemesterCourseKctk> iPage,@Param("v") JwSemesterCourseKctkVo vo);
}
