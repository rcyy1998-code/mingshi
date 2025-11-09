package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class QdxxVo extends PageVo {
    private Long courseId;
    private Long organizationId;
    private Long semesterId;
    private String rq;
}
