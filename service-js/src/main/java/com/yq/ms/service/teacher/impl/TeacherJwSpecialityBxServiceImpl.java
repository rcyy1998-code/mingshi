package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;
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

    @Override
    public void xzbx(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        teacherJwSpecialityBxMapper.insert(teacherJwSpecialitybx);
    }

    @Override
    public void scbx(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        teacherJwSpecialityBxMapper.deleteById(teacherJwSpecialitybx);
    }

    @Override
    public void xgbx(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        TeacherJwSpecialityBx teacherJwSpecialityBx = teacherJwSpecialityBxMapper.selectById(teacherJwSpecialitybx.getJwSpecialityDlId());
        teacherJwSpecialityBx.setJwSpecialityBxId(teacherJwSpecialityBx.getJwSpecialityBxId());
        teacherJwSpecialityBxMapper.updateById(teacherJwSpecialityBx);
    }

    @Override
    public List<TeacherJwSpecialityBx> all(TeacherJwSpecialityBx teacherJwSpecialitybx) {
        List<TeacherJwSpecialityBx> all = teacherJwSpecialityBxMapper.all(teacherJwSpecialitybx);
        return all;
    }
}
