package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwCourseVo extends PageVo {
    private String name;
    private Long dlId;
    private Long zyId;
    private Long bxId;
    private Double ys;
    private Double ss;
    private Double ls;
}
