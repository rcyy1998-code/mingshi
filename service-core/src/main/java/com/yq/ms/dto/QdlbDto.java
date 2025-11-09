package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class QdlbDto {
    private Long id;
    private String studentName;
    private Long studentId;
    private String img;
    private Integer dqkc;
    private Integer zkc;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date sj;//时间
    private String ly;//理由
    private Long qdid;
    private Long qjid;
    private String phone;
    /**
     * 签到类型：1-用户自己签到  2-学管师代签  3-教师代签
     */
    private Integer type;
    private String classroomName;
    private String courseName;
    private String teacherName;
    private String dlName;
    private String zyName;
    private String bxName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date qdsj;
    private String sf;
}
