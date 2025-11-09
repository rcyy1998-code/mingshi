package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class KcjhVo extends PageVo {


    /**
     * 学期id
     */
    private Long semesterId;

    /**
     * 机构id
     */
    private Long organizationId;
    private String organizationName;//机构名称
    private String courseName;//课程名称
    private String semesterName;//学期名称
    private Long teacherId;


    /**
     * 1-已上传 2-未上传
     * */
    private Integer state;

    private Long dlId;//大类
    private Long zyId;//专业
    private Long bxId;//班型
}
