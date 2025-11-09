package com.yq.ms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class KcjhDto {
    private Long id;
    private String dlName;
    private String zyName;
    private String bxName;
    private Long courseId;
    private Long semesterId;
    private Long organizationId;
    private String courseName;
    private String semesterName;
    /**
     * 状态：0-排课中 1-报名中 2-上课中 3-结束
     */
    private Integer state;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date scsj;

    /**
     * 剩余报名数
     * */
    private Integer sykbm;
    /**
     * 费用
     */
    private BigDecimal fy;
    private Integer zkc;
    private Long kcdgId;
    private String dgjs;
    private String organizationName;
    private Long teacherId;

    private Integer zsrs=0;
}
