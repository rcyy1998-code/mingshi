package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityMapper;
import com.yq.ms.service.teacher.TeacherJwSpecialityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * <p>
 * 老师-大类专业 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherJwSpecialityServiceImpl extends ServiceImpl<TeacherJwSpecialityMapper, TeacherJwSpeciality> implements TeacherJwSpecialityService {

    @Resource
    TeacherJwSpecialityMapper teacherJwSpecialityMapper;


    @Override
    public void xzdlzy(TeacherJwSpeciality teacherJwSpeciality) {
        QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",teacherJwSpeciality.getTeacherId());
        queryWrapper.eq("jw_speciality_zy_id",teacherJwSpeciality.getJwSpecialityZyId());
        boolean exists = teacherJwSpecialityMapper.exists(queryWrapper);
        if (exists){
            throw new MyException("大类专业重复");
        }
        teacherJwSpecialityMapper.insert(teacherJwSpeciality);
    }

    @Override
    public void xgdlzy(TeacherJwSpeciality teacherJwSpeciality) {
        TeacherJwSpeciality speciality = teacherJwSpecialityMapper.selectById(teacherJwSpeciality.getId());
        speciality.setS1(teacherJwSpeciality.getS1());
        speciality.setS2(teacherJwSpeciality.getS2());
        speciality.setS3(teacherJwSpeciality.getS3());
        speciality.setS4(teacherJwSpeciality.getS4());
        speciality.setS5(teacherJwSpeciality.getS5());
        speciality.setS6(teacherJwSpeciality.getS6());
        speciality.setS7(teacherJwSpeciality.getS7());
        speciality.setS8(teacherJwSpeciality.getS8());
        speciality.setS9(teacherJwSpeciality.getS9());
        teacherJwSpecialityMapper.updateById(speciality);
    }

    @Override
    public void scdlzy(TeacherJwSpeciality teacherJwSpeciality) {
        teacherJwSpecialityMapper.deleteById(teacherJwSpeciality.getId());
    }
}
