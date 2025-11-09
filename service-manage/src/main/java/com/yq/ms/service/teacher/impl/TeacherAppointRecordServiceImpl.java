package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAppointRecord;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.teacher.TeacherAppointRecordMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.teacher.TeacherAppointRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 老师-聘任记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherAppointRecordServiceImpl extends ServiceImpl<TeacherAppointRecordMapper, TeacherAppointRecord> implements TeacherAppointRecordService {

    @Resource
    TeacherAppointRecordMapper teacherAppointRecordMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;
    @Override
    public void updateState(TeacherAppointRecord teacherAppointRecord) {
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherAppointRecord.getTeacherId());
        if (teacherInformation.getState()==0){
            teacherInformation.setState(teacherAppointRecord.getState());
            teacherInformationMapper.updateById(teacherInformation);

            teacherAppointRecordMapper.insert(teacherAppointRecord);
        }

    }

    @Override
    public List<TeacherAppointRecord> list(PageVo pageVo) {
        List<TeacherAppointRecord> list = teacherAppointRecordMapper.list(pageVo);
        return list;
    }
}
