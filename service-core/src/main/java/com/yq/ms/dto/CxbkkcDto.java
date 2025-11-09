package com.yq.ms.dto;

import lombok.Data;

@Data
public class CxbkkcDto {
    private Long id;
    private Long semesterId;
    private String semesterName;
    private Long organizationId;
    private String organizationName;
    private Long courseId;
    private String courseName;
    private Long studentId;
    private String dlName;
    private String zyName;
    private String bxName;
    private Integer bkrs;
    private Integer zdkc;
}
