package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.JwSemesterCourseUserDto;
import com.yq.ms.dto.QdlbDto;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.vo.JwSemesterCourseUserVo;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-学员 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-02
 */
public interface JwSemesterCourseUserService extends IService<JwSemesterCourseUser> {

    IPage<JwSemesterCourseUserDto> page(JwSemesterCourseUserVo vo);
    List<QdlbDto> qdxy(JwSemesterCourseUser jwSemesterCourseUser);
    List<QdlbDto> gqxy(JwSemesterCourseUser jwSemesterCourseUser);
    List<QdlbDto> qjxy(JwSemesterCourseUser jwSemesterCourseUser);
    List<QdlbDto> qdlb(JwSemesterCourseUser jwSemesterCourseUser);
    JwSemesterCourseUserDto get(Long id);
    List<JwSemesterCourseUserDto> kcb(JwSemesterCourseUserVo vo);

}
