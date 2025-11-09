package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class XyqdVo extends PageVo {
    private Long semesterId;
    private Long organizationId;
    private Long courseId;
    private Long userId;
}
