package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityBxMapper;
import com.yq.ms.service.teacher.TeacherJwSpecialityBxService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 老师-大类专业-班型 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherJwSpecialityBxServiceImpl extends ServiceImpl<TeacherJwSpecialityBxMapper, TeacherJwSpecialityBx> implements TeacherJwSpecialityBxService {

    @Resource
    TeacherJwSpecialityBxMapper teacherJwSpecialityBxMapper;
    @Resource
    JwCourseMapper jwCourseMapper;

    @Override
    public void xzbx(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        QueryWrapper<TeacherJwSpecialityBx> teacherJwSpecialityBxQueryWrapper=new QueryWrapper<>();
        teacherJwSpecialityBxQueryWrapper.eq("jw_speciality_dl_id",teacherJwSpecialitybx.getJwSpecialityDlId());
        teacherJwSpecialityBxQueryWrapper.eq("jw_speciality_zy_id",teacherJwSpecialitybx.getJwSpecialityZyId());
//        teacherJwSpecialityBxQueryWrapper.eq("jw_speciality_bx_id",teacherJwSpecialitybx.getJwSpecialityBxId());
        teacherJwSpecialityBxQueryWrapper.eq("teacher_id",teacherJwSpecialitybx.getTeacherId());
        boolean exists = teacherJwSpecialityBxMapper.exists(teacherJwSpecialityBxQueryWrapper);
        if (exists){
            throw new MyException("数据重复");
        }
        teacherJwSpecialityBxMapper.insert(teacherJwSpecialitybx);
    }

    @Override
    public void scbx(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        teacherJwSpecialityBxMapper.deleteById(teacherJwSpecialitybx.getId());
    }

    @Override
    public void xgbx(TeacherJwSpecialityBx teacherJwSpecialitybx) {

        QueryWrapper<TeacherJwSpecialityBx> teacherJwSpecialityBxQueryWrapper=new QueryWrapper<>();
        teacherJwSpecialityBxQueryWrapper.eq("jwSpeciality_dl_id",teacherJwSpecialitybx.getJwSpecialityDlId());
        teacherJwSpecialityBxQueryWrapper.eq("jwSpeciality_zy_id",teacherJwSpecialitybx.getJwSpecialityZyId());
        teacherJwSpecialityBxQueryWrapper.eq("jwSpeciality_bx_id",teacherJwSpecialitybx.getJwSpecialityBxId());
        teacherJwSpecialityBxQueryWrapper.eq("teacher_id",teacherJwSpecialitybx.getTeacherId());
        boolean exists = teacherJwSpecialityBxMapper.exists(teacherJwSpecialityBxQueryWrapper);
        if (exists){
            throw new MyException("班型重复");
        }

        TeacherJwSpecialityBx teacherJwSpecialityBx = teacherJwSpecialityBxMapper.selectById(teacherJwSpecialitybx.getId());
        teacherJwSpecialityBx.setJwSpecialityDlId(teacherJwSpecialityBx.getJwSpecialityDlId());
        teacherJwSpecialityBx.setJwSpecialityZyId(teacherJwSpecialityBx.getJwSpecialityZyId());
        teacherJwSpecialityBx.setJwSpecialityBxId(teacherJwSpecialityBx.getJwSpecialityBxId());
        teacherJwSpecialityBx.setAgeMax(teacherJwSpecialityBx.getAgeMax());
        teacherJwSpecialityBx.setAgeMin(teacherJwSpecialityBx.getAgeMin());
        teacherJwSpecialityBxMapper.updateById(teacherJwSpecialityBx);
    }

    @Override
    public List<TeacherJwSpecialityBx> all(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        List<TeacherJwSpecialityBx> all = teacherJwSpecialityBxMapper.all(teacherJwSpecialitybx);
        return all;
    }

    @Override
    public List<TeacherInformation> gjbxcxjs(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        JwCourse course = jwCourseMapper.selectById(teacherJwSpecialitybx.getId());
        List<TeacherInformation> gjbxcxjs = teacherJwSpecialityBxMapper.gjbxcxjs1(course);
        return gjbxcxjs;
    }
}
