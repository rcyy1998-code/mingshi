package com.yq.ms.service.teacher;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yq.ms.entity.common.PageVo;
import com.yq.ms.entity.teacher.TeacherAppointRecord;

import java.util.List;

/**
 * <p>
 * 老师-聘任记录 服务类
 * </p>
 *
 * @author zh
 * @since 2024-07-04
 */
public interface TeacherAppointRecordService extends IService<TeacherAppointRecord> {

    void updateState(TeacherAppointRecord teacherAppointRecord);

    List<TeacherAppointRecord> list(PageVo pageVo);
}
