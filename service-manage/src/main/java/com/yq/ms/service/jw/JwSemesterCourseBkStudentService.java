package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwSemesterCourseBkStudent;

/**
 * <p>
 * 教务-学期-课程-补课课程-学员 服务类
 * </p>
 *
 * @author zh
 * @since 2024-08-21
 */
public interface JwSemesterCourseBkStudentService extends IService<JwSemesterCourseBkStudent> {

    IPage<JwSemesterCourseBkStudent> page(PageVo vo);

    void add(JwSemesterCourseBkStudent jwSemesterCourseBkStudent);
}
