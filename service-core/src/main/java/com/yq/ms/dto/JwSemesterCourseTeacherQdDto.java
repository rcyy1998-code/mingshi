package com.yq.ms.dto;

import lombok.Data;

@Data
public class JwSemesterCourseTeacherQdDto {
    private Long id;
    private String semesterName;
    private String courseName;
    private String dlName;
    private String zyName;
    private String bxName;
    private Integer dqkc;
    private Integer zkc;
    private String phone;
    private Long qdId;
}
