package com.yq.ms.service.jw;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.dto.KckcDto;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseKcyj;
import com.yq.ms.vo.JwSemesterCourseKcyjVo;

import java.util.List;

/**
 * <p>
 * 教务-学期-课程-课程移交 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
public interface JwSemesterCourseKcyjService extends IService<JwSemesterCourseKcyj> {
    IPage<JwSemesterCourseKcyj> page(JwSemesterCourseKcyjVo vo);

    void audit(JwSemesterCourseKcyj jwSemesterCourseKcyj);


    void add(JwSemesterCourseKcyj jwSemesterCourseKcyj);


    List<KckcDto> kckc(JwSemesterCourseKcyj jwSemesterCourseKcyj);
}
