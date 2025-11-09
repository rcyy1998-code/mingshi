package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class QdxxDto {
    private Long id;
    private Integer dqkc;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skkssj;
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skjssj;
    private Integer qdrs;
    private Integer zrs;
    //签到状态：0-未开始  1-已开始 2-已结束
    private Integer qdzt;
}
