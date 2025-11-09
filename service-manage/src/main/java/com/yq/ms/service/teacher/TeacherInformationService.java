package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;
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

    void add(TeacherInformation teacherInformation);
    void update(TeacherInformation teacherInformation);
    void delete(TeacherInformation teacherInformation);
    void audit(TeacherInformation teacherInformation);
    IPage<TeacherInformation> page(TeacherInformationVo vo);
    IPage<TeacherInformation> pageSzgl(TeacherInformationVo vo);
    IPage<TeacherInformation> pageJsc(TeacherInformationVo vo);
    TeacherInformation get(TeacherInformationVo vo);

    TeacherInformation gjsfzcx(TeacherInformation teacherInformation);

    IPage<JwCourse> kcList(PageVo vo);

    List<TeacherInformation> list1(TeacherInformationVo vo1);
}
