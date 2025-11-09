package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JwSemesterCourseXgsDto;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.jw.JwSemesterCourseXgs;
import com.yq.ms.vo.JwSemesterCourseXgsVo;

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

    void update(JwSemesterCourseXgsVo vo);
    void delete(JwSemesterCourseXgsVo vo);

    List<JwSemesterCourseXgsDto> kfp(JwSemesterCourseXgsVo vo);
    List<JwCourse> yfp(JwSemesterCourseXgsVo vo);
    List<QdlbDto> qdlb(JwSemesterCourseUser jwSemesterCourseUser);
}
