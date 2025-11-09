package com.yq.ms.service.teacher.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.MyException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAllocationRecord;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.mapper.teacher.TeacherAllocationRecordMapper;
import com.yq.ms.mapper.teacher.TeacherInformationMapper;
import com.yq.ms.service.teacher.TeacherAllocationRecordService;
import com.yq.ms.vo.TeacherAllocationRecordVo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;

/**
 * <p>
 * 老师-分配记录 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
@Service
@Transactional
public class TeacherAllocationRecordServiceImpl extends ServiceImpl<TeacherAllocationRecordMapper, TeacherAllocationRecord> implements TeacherAllocationRecordService {

    @Resource
    TeacherAllocationRecordMapper teacherAllocationRecordMapper;
    @Resource
    TeacherInformationMapper teacherInformationMapper;

    @Override
    public void fp(TeacherAllocationRecord teacherAllocationRecord) {
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherAllocationRecord.getTeacherId());
        if (teacherInformation.getOrganizationId()==teacherAllocationRecord.getOrganizationId()){
            throw new MyException("分配失败");
        }
        QueryWrapper<TeacherAllocationRecord> queryWrapper22=new QueryWrapper<>();
        queryWrapper22.eq("teacher_id",teacherAllocationRecord.getTeacherId());
        queryWrapper22.eq("organization_id",teacherAllocationRecord.getOrganizationId());
        queryWrapper22.eq("type",1);
        boolean exists = teacherAllocationRecordMapper.exists(queryWrapper22);
        if (exists){
            throw new MyException("分配失败:只能分配本机构的人员");
        }

        QueryWrapper<TeacherAllocationRecord> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",teacherAllocationRecord.getTeacherId());
        queryWrapper.eq("organization_id",teacherAllocationRecord.getOrganizationId());
        queryWrapper.ge("over_time",new Date());
        Long aLong = teacherAllocationRecordMapper.selectCount(queryWrapper);
        if (aLong>0){
            throw new MyException("请不要重复分配");
        }

        teacherAllocationRecord.setTeacherType(teacherInformation.getType());
        teacherAllocationRecord.setType(2);
        teacherAllocationRecord.setAuditState(1);
        teacherAllocationRecord.setAuditTime(new Date());

        teacherAllocationRecordMapper.insert(teacherAllocationRecord);
    }

    @Override
    public void sq(TeacherAllocationRecord teacherAllocationRecord) {
        TeacherInformation teacherInformation = teacherInformationMapper.selectById(teacherAllocationRecord.getTeacherId());
        if (teacherInformation.getOrganizationId()==UserThreadLocal.get().getOrganizationId()){
            throw new MyException("申请失败");
        }

        teacherAllocationRecord.setOrganizationId(UserThreadLocal.get().getOrganizationId());
        QueryWrapper<TeacherAllocationRecord> queryWrapper=new QueryWrapper<>();
        queryWrapper.eq("teacher_id",teacherAllocationRecord.getTeacherId());
        queryWrapper.eq("organization_id",teacherAllocationRecord.getOrganizationId());
        queryWrapper.ge("over_time",new Date());
        Long aLong = teacherAllocationRecordMapper.selectCount(queryWrapper);
        if (aLong>0){
            throw new MyException("请不要重复申请");
        }

        teacherAllocationRecord.setTeacherType(teacherInformation.getType());
        teacherAllocationRecord.setType(3);
        teacherAllocationRecord.setAuditState(0);
        teacherAllocationRecordMapper.insert(teacherAllocationRecord);
    }

    @Override
    public void audit(TeacherAllocationRecord teacherAllocationRecord) {
        TeacherAllocationRecord allocationRecord = teacherAllocationRecordMapper.selectById(teacherAllocationRecord.getId());

        allocationRecord.setAuditTime(new Date());
        allocationRecord.setAuditState(teacherAllocationRecord.getAuditState());
        allocationRecord.setAuditExplain(teacherAllocationRecord.getAuditExplain());
        allocationRecord.setBeginTime(teacherAllocationRecord.getBeginTime());
        allocationRecord.setOverTime(teacherAllocationRecord.getOverTime());
        allocationRecord.setAuditUserId(UserThreadLocal.get().getId());
        teacherAllocationRecordMapper.updateById(allocationRecord);
    }

    @Override
    public IPage<TeacherInformation> page(TeacherAllocationRecordVo pageVo) {
        IPage<TeacherInformation> iPage=new Page<>(pageVo.getPage(),pageVo.getSize());
        if (pageVo.getOrganizationId()!=null && pageVo.getOrganizationId().compareTo(-1l)==0){
            pageVo.setOrganizationId(null);
        }
        teacherAllocationRecordMapper.page(iPage,pageVo);
        return iPage;
    }
}
