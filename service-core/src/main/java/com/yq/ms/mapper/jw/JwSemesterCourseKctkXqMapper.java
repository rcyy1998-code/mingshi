package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.jw.JwSemesterCourseKctkXq;
import com.yq.ms.vo.JwSemesterCourseKctkXqVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 教务-学期-课程-课程退课_详情 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
public interface JwSemesterCourseKctkXqMapper extends BaseMapper<JwSemesterCourseKctkXq> {


    IPage<JwSemesterCourseKctkXq> page(IPage<JwSemesterCourseKctkXq> iPage,@Param("v") JwSemesterCourseKctkXqVo vo);
}
