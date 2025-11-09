package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;

import java.util.List;

/**
 * <p>
 * 老师-大类专业-班型 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherJwSpecialityBxService extends IService<TeacherJwSpecialityBx> {

    /**
     * 修改班型
     * */
    void xzbx(TeacherJwSpecialityBx teacherJwSpecialitybx);
    void scbx(TeacherJwSpecialityBx teacherJwSpecialitybx);
    void xgbx(TeacherJwSpecialityBx teacherJwSpecialitybx);

    List<TeacherJwSpecialityBx> all(TeacherJwSpecialityBx teacherJwSpecialitybx);

    List<TeacherInformation> gjbxcxjs(TeacherJwSpecialityBx teacherJwSpecialitybx);
}
