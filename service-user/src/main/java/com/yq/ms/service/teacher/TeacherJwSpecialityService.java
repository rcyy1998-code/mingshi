package com.yq.ms.service.teacher;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;

import java.util.List;

public interface TeacherJwSpecialityService extends IService<TeacherJwSpeciality> {
    List<TeacherJwSpeciality> all(Long teacherId);
}
