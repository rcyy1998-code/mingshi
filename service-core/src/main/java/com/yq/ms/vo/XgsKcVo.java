package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class XgsKcVo extends PageVo {
    private Long teacherId;
    private String ksrq;
    private String jsrq;
    private Integer state;//课程状态
    private Long organizationId;
    private String rq;
}
