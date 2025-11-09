package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.CxbkkcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemester;
import com.yq.ms.entity.jw.JwSemesterCourseBk;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-补课课程 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
public interface JwSemesterCourseBkMapper extends BaseMapper<JwSemesterCourseBk> {

    List<CxbkkcDto> cxbkkc(@Param("v") JwSemesterCourseBk jwSemesterCourseBk);
    Integer cxbkkc1(@Param("semesterId") Long semesterId,@Param("organizationId") Long organizationId,@Param("courseId") Long courseId);
    Integer cxbkkc2(@Param("semesterId") Long semesterId,@Param("organizationId") Long organizationId,@Param("courseId") Long courseId);

    List<JwSemesterCourseBk> cxqrbkkc(@Param("v") JwSemesterCourseBk jwSemesterCourseBk);
    List<CxbkkcDto> cxbkjg(@Param("v") JwSemesterCourseBk jwSemesterCourseBk);

    List<CxbkkcDto> cxbkxy(@Param("v") JwSemesterCourseBk jwSemesterCourseBk);


    IPage<JwSemester> cxxybkxq(IPage<JwSemester> iPage,@Param("id") Long id);
}
