package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

import java.util.List;

@Data
public class JwSemesterCourseXgsVo extends PageVo {
    private Long dlId;
    private Long zyId;
    private Long bxId;
    private Long teacherId;
    private List<Long> ids;
}
