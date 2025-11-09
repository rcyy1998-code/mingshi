package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAllocationRecord;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.vo.TeacherAllocationRecordVo;

/**
 * <p>
 * 老师-分配记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherAllocationRecordService extends IService<TeacherAllocationRecord> {


    /**
     * 分配教师
     * */
    void fp(TeacherAllocationRecord teacherAllocationRecord);

    /**
     * 申请教师
     * */
    void sq(TeacherAllocationRecord teacherAllocationRecord);

    void audit(TeacherAllocationRecord teacherAllocationRecord);

    IPage<TeacherInformation> page(TeacherAllocationRecordVo pageVo);
}
