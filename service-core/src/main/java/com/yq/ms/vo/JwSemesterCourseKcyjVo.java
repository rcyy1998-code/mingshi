package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwSemesterCourseKcyjVo extends PageVo {

    /**
     * 课程时间id
     */
    private Long timetableId;
    /**
     * 移交教师id
     */
    private Long yjjsId;

    /**
     * 被移交教师id
     */
    private Long byjjsId;

    private Long organizationId;

    private Integer cxjg;
    private Long organizationId1;
    private Long semesterId;
    private Long courseId;
}
