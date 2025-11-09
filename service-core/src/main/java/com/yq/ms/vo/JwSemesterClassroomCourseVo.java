package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

import java.util.List;

@Data
public class JwSemesterClassroomCourseVo extends PageVo {

    /**
     * 学期id
     */
    private Long semesterId;
    /**
     * 机构id
     */
    private Long organizationId;

    /**
     * 教室id
     */
    private Long classroomId;
    /**
     * 周几:1-周一
     */
    private Integer sksjNumber;

    /**
     * 上课开始时间
     */
    private String skkssj;

    /**
     * 上课结束时间
     */
    private String skjssj;

    /**
     * 上课时长
     */
    private Integer sksc;

    /**
     * 间隔休息时间
     */
    private Integer jgxxsj;


    /**
     * 休息时间段 12:00-13:00
     */
    private List<String> xxsjds;
}
