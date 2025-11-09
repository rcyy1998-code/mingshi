package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class KckcDto {
    private Long id;
    private Integer dqkc;
    private Integer zkc;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;

    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skkssj;
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private Date skjssj;
}
