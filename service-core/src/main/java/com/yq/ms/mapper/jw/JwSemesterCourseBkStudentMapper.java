package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseBk;
import com.yq.ms.entity.jw.JwSemesterCourseBkStudent;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-补课课程-学员 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
public interface JwSemesterCourseBkStudentMapper extends BaseMapper<JwSemesterCourseBkStudent> {

    List<JwSemesterCourseBkStudent> bySemesterId(Long semesterId);


    List<JwSemesterCourseBkStudent> cxbkxy(@Param("v") JwSemesterCourseBk jwSemesterCourseBk);

    IPage<JwSemesterCourseBkStudent> page(IPage<JwSemesterCourseBkStudent> iPage,@Param("v") PageVo vo);
}
