package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class JwSemesterCourseTimetableDto {
    private Long id;
    private String organizationName;
    private String courseName;
    private Long semesterId;
    private Long organizationId;
    private Long courseId;
    private Integer dqkc;
    private Integer zkc;
    private Integer zrs;
    private Integer qdrs;

    private Integer state;//课程状态
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;//日期
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private String skkssj;//上课开始时间
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private String skjssj;//上课结束时间

    private Long qdid;
    private String address;
    private String classroomName;
}
