package com.yq.ms.mapper.teacher;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAllocationRecord;
import com.yq.ms.entity.teacher.TeacherInformation;
import com.yq.ms.vo.TeacherAllocationRecordVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 老师-分配记录 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherAllocationRecordMapper extends BaseMapper<TeacherAllocationRecord> {


    IPage<TeacherInformation> page(IPage<TeacherInformation> iPage, @Param("v") TeacherAllocationRecordVo pageVo);
}
