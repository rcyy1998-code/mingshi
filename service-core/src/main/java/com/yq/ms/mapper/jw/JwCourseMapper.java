package com.yq.ms.mapper.jw;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.vo.JwCourseVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 教务-课程信息 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
public interface JwCourseMapper extends BaseMapper<JwCourse> {

    IPage<JwCourse> page(IPage<JwCourse> iPage,@Param("v") JwCourseVo vo);

    JwCourse get(Long id);

    List<JwCourse> cxsclb(Long userId);
}
