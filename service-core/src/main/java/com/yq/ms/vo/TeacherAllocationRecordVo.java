package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class TeacherAllocationRecordVo extends PageVo {

    /**
     * 教师类型：1-教师，2-学管师，3-名师
     */
    private Integer teacherType;
    private String name;
    private Long teacherId;
}
