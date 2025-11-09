package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class JskcDto {
    private Long id;
    private String name;
    private String dlName;
    private String zyName;
    private String organizationName;
    private String semesterName;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    private Integer number;
    private Long courseId;
    private Long organizationId;
    private Long semesterId;
}
