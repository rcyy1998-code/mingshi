package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwSemesterCourseKctkXq;
import com.yq.ms.vo.JwSemesterCourseKctkXqVo;

/**
 * <p>
 * 教务-学期-课程-课程退课_详情 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
public interface JwSemesterCourseKctkXqService extends IService<JwSemesterCourseKctkXq> {

    IPage<JwSemesterCourseKctkXq> page(JwSemesterCourseKctkXqVo vo);

    void updateFylx(JwSemesterCourseKctkXq jwSemesterCourseKctkXq);

    JwSemesterCourseKctkXq get(JwSemesterCourseKctkXq jwSemesterCourseKctkXq);
}
