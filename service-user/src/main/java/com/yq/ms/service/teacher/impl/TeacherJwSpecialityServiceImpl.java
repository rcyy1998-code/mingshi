package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.jw.JwSpeciality;
import com.yq.ms.entity.teacher.TeacherJwSpeciality;
import com.yq.ms.entity.teacher.TeacherJwSpecialityBx;
import com.yq.ms.mapper.jw.JwSpecialityMapper;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityBxMapper;
import com.yq.ms.mapper.teacher.TeacherJwSpecialityMapper;
import com.yq.ms.service.teacher.TeacherJwSpecialityBxService;
import com.yq.ms.service.teacher.TeacherJwSpecialityService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TeacherJwSpecialityServiceImpl extends ServiceImpl<TeacherJwSpecialityMapper, TeacherJwSpeciality> implements TeacherJwSpecialityService {
    @Resource
    TeacherJwSpecialityMapper teacherJwSpecialityMapper;
    @Resource
    JwSpecialityMapper jwSpecialityMapper;
    @Override
    public List<TeacherJwSpeciality> all(Long teacherId) {
        QueryWrapper<TeacherJwSpeciality> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",teacherId);
        List<TeacherJwSpeciality> teacherJwSpecialities = teacherJwSpecialityMapper.selectList(queryWrapper);
        for (int i = 0; i < teacherJwSpecialities.size(); i++) {
            JwSpeciality dl = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityDlId());
            if (dl!=null){
                teacherJwSpecialities.get(i).setJwSpecialityDlName(dl.getName());
            }
            JwSpeciality zy = jwSpecialityMapper.selectById(teacherJwSpecialities.get(i).getJwSpecialityZyId());
            if (zy!=null){
                teacherJwSpecialities.get(i).setJwSpecialityZyName(zy.getName());
            }
        }
        return teacherJwSpecialities;
    }
}
