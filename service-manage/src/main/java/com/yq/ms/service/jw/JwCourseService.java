package com.yq.ms.service.jw;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.vo.JwCourseVo;

/**
 * <p>
 * 教务-课程信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-23
 */
public interface JwCourseService extends IService<JwCourse> {

    void add(JwCourse jwCourse);
    void update(JwCourse jwCourse);
    void delete(JwCourse jwCourse);
    IPage<JwCourse> page(JwCourseVo vo);

    JwCourse get(Long id);
}
