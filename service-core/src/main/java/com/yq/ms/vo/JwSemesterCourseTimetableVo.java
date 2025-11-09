package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwSemesterCourseTimetableVo extends PageVo {
    private Long teacherId;
    private Long courseId;
    private Long semesterId;
    private Long organizationId;
    private String ksrq;
    private String jsrq;
    private Integer state;//课程状态
    private Integer year;
    private Integer month;
    private String rq;
}
