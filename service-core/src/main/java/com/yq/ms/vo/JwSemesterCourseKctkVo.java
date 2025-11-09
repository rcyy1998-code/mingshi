package com.yq.ms.vo;

import com.yq.ms.entity.common.PageVo;
import lombok.Data;

@Data
public class JwSemesterCourseKctkVo extends PageVo {
    /**
     * 学期id
     */
    private Long semesterId;
    /**
     *
     */
    private Long dlId;
    /**
     *
     */
    private Long zyId;
}
