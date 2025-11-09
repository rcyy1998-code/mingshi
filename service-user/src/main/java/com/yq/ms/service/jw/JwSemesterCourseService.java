package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourse;
import com.yq.ms.vo.JwSemesterCourseVo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
public interface JwSemesterCourseService extends IService<JwSemesterCourse> {

    IPage<JwCourse> cxsykc(JwSemesterCourseVo vo);
}
