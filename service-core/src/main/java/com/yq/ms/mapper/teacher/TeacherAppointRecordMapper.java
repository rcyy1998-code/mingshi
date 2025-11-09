package com.yq.ms.mapper.teacher;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAppointRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 老师-聘任记录 Mapper 接口
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherAppointRecordMapper extends BaseMapper<TeacherAppointRecord> {

    List<TeacherAppointRecord> list(@Param("v") PageVo pageVo);
}
