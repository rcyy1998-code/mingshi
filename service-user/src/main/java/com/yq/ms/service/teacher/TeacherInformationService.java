package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.vo.TeacherInformationVo;

import java.util.List;

/**
 * <p>
 * 老师信息 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherInformationService extends IService<TeacherInformation> {

    IPage<TeacherInformation> page(TeacherInformationVo vo);
    TeacherInformation get(Long id);

    List<TeacherInformation> kcjslb(TeacherInformation teacherInformation);
    void update(TeacherInformation teacherInformation);
}
