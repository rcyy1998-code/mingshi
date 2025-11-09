package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;

/**
 * <p>
 * 老师-大类专业 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherJwSpecialityService extends IService<TeacherJwSpeciality> {

    /**
     * 新增大类、专业
     * */
    void xzdlzy(TeacherJwSpeciality teacherJwSpeciality);
    void xgdlzy(TeacherJwSpeciality teacherJwSpeciality);
    void scdlzy(TeacherJwSpeciality teacherJwSpeciality);
}
