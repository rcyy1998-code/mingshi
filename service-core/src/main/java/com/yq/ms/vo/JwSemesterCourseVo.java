package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwSemesterCourseVo extends PageVo {
    private String d;
    private Long dlId;
    private Long zyId;
    private Long bxId;
    private Long teacherId;
}
