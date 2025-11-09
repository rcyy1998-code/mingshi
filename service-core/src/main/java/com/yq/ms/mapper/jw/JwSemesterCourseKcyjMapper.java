package com.yq.ms.mapper.jw;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.dto.KckcDto;
import com.yq.ms.dto.WdkcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseKcyj;
import com.yq.ms.vo.JwSemesterCourseKcyjVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-课程移交 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
public interface JwSemesterCourseKcyjMapper extends BaseMapper<JwSemesterCourseKcyj> {

    IPage<JwSemesterCourseKcyj> page(IPage<JwSemesterCourseKcyj> iPage,@Param("v") JwSemesterCourseKcyjVo vo);



    List<WdkcDto> wdkc(@Param("v") JwSemesterCourseKcyj jwSemesterCourseKcyj);
    List<KckcDto> kckc(@Param("v") JwSemesterCourseKcyj jwSemesterCourseKcyj);
}
