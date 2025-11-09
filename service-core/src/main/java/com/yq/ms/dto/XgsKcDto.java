package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class XgsKcDto {
    private Long id;
    private String teacherName;
    private String organizationName;
    private Long courseId;
    private String courseName;
    private Integer dqkc;
    private Integer zkc;

    private Integer state;//课程状态
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date rq;//日期
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private String skkssj;//上课开始时间
    @JsonFormat(pattern = "HH:mm", timezone = "GMT+8")
    private String skjssj;//上课结束时间

    private Long qdid;
}
